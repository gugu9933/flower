var currentProducts = [];
var filteredProducts = [];
var cartCount = 0;
var API_BASE = '/wangshangchaoshi';
var DEFAULT_FLOWER_IMAGES = [
    '/wangshangchaoshi/upload/real/rose/rose-1.jpg',
    '/wangshangchaoshi/upload/real/sunflower/sunflower-1.jpg',
    '/wangshangchaoshi/upload/real/tulip/tulip-1.jpg',
    '/wangshangchaoshi/upload/real/daisy/daisy-1.jpg',
    '/wangshangchaoshi/upload/real/dandelion/dandelion-1.jpg',
    '/wangshangchaoshi/upload/real/rose/rose-2.jpg',
    '/wangshangchaoshi/upload/real/tulip/tulip-2.jpg',
    '/wangshangchaoshi/upload/real/daisy/daisy-2.jpg',
    '/wangshangchaoshi/upload/real/sunflower/sunflower-2.jpg',
    '/wangshangchaoshi/upload/real/rose/rose-3.jpg',
    '/wangshangchaoshi/upload/real/tulip/tulip-3.jpg',
    '/wangshangchaoshi/upload/real/daisy/daisy-3.jpg'
];

var occasionRules = {
    '表白': ['玫瑰', '满天星', '郁金香'],
    '生日': ['向日葵', '郁金香', '雏菊', '百合'],
    '求婚': ['玫瑰', '百合'],
    '母亲节': ['康乃馨', '百合'],
    '探望': ['百合', '雏菊'],
    '婚礼': ['百合', '玫瑰'],
    '道歉': ['玫瑰', '满天星'],
    '毕业': ['向日葵', '郁金香'],
    '纪念日': ['玫瑰', '郁金香', '百合']
};

var targetRules = {
    '恋人': ['玫瑰', '郁金香', '满天星'],
    '母亲': ['康乃馨', '百合'],
    '朋友': ['向日葵', '雏菊', '郁金香'],
    '老师': ['百合', '康乃馨'],
    '长辈': ['百合', '康乃馨'],
    '自己': ['雏菊', '郁金香', '向日葵']
};

(function init() {
    loadProducts();
    loadCartCount();
    var search = window.location.search;
    if (!search) {
        try {
            var iframeUrl = localStorage.getItem('iframeUrl') || '';
            var qIndex = iframeUrl.indexOf('?');
            if (qIndex >= 0) search = iframeUrl.substring(qIndex);
        } catch (e) {}
    }
    var params = new URLSearchParams(search);
    var pref = params.get('preference');
    var occ = params.get('occasion');
    if (pref || occ) {
        setTimeout(function() {
            if (pref) setSelectValue('preference', pref);
            if (occ) setSelectValue('occasion', occ);
            onFilterChange();
        }, 300);
    }
})();

function $(id) { return document.getElementById(id); }
function _html(id, html) { var el = $(id); if (el) el.innerHTML = html; }
function _val(id) { var el = $(id); return el ? el.value : ''; }
function _text(id, text) { var el = $(id); if (el) el.textContent = text; }

function setSelectValue(id, targetValue) {
    var sel = $(id);
    if (!sel) return;
    for (var i = 0; i < sel.options.length; i++) {
        if (sel.options[i].value === targetValue || sel.options[i].text === targetValue) {
            sel.value = sel.options[i].value;
            break;
        }
    }
}

function fallbackImageById(id) {
    var num = parseInt(id, 10);
    if (!num || num < 1) return DEFAULT_FLOWER_IMAGES[0];
    return DEFAULT_FLOWER_IMAGES[(num - 1) % DEFAULT_FLOWER_IMAGES.length];
}

function normalizeProduct(product) {
    var normalized = Object.assign({}, product || {});
    normalized.price = parseFloat(normalized.price || normalized.shangpinjiage || 0) || 0;
    normalized.sales = parseInt(normalized.savescolume || normalized.xiaoliang || 0, 10) || 0;
    normalized.name = normalized.shangpinmingcheng || normalized.name || '花礼商品';
    normalized.category = normalized.shangpinfenlei || normalized.category || '';
    normalized.description = normalized.shangpinxiangqing || normalized.description || normalized.content || '';
    normalized.tupian = resolveFlowerImage(normalized);
    normalized.fallbackImage = getFlowerImageFallback(normalized) || fallbackImageById(normalized.id);
    return normalized;
}

async function loadProducts() {
    try {
        var resp = await fetch(API_BASE + '/shangpinxinxi/list');
        var result = await resp.json();
        if (result.code === 0 && result.data) {
            currentProducts = (result.data.list || result.data.records || []).map(normalizeProduct);
        }
        if (!currentProducts.length) currentProducts = getDefaultProducts();
    } catch (e) {
        currentProducts = getDefaultProducts();
    }
    onFilterChange();
}

function getDefaultProducts() {
    return [
        { id: 1, shangpinmingcheng: '红玫瑰花束·心动告白', shangpinfenlei: '玫瑰', price: 199.00, savescolume: 156, shangpinxiangqing: '适合表白、纪念日、求婚场景，氛围浓烈浪漫。' },
        { id: 2, shangpinmingcheng: '百合花束·纯洁之选', shangpinfenlei: '百合', price: 168.00, savescolume: 132, shangpinxiangqing: '适合探望、送长辈、婚礼和正式场合。' },
        { id: 3, shangpinmingcheng: '康乃馨花球·暖心款', shangpinfenlei: '康乃馨', price: 128.00, savescolume: 145, shangpinxiangqing: '适合母亲节、感谢老师、日常问候。' },
        { id: 4, shangpinmingcheng: '向日葵花束·毕业季', shangpinfenlei: '向日葵', price: 99.00, savescolume: 189, shangpinxiangqing: '适合毕业、生日、送朋友，氛围明快。' },
        { id: 5, shangpinmingcheng: '郁金香花束·婚礼款', shangpinfenlei: '郁金香', price: 188.00, savescolume: 98, shangpinxiangqing: '适合纪念日、婚礼和轻奢表达。' },
        { id: 6, shangpinmingcheng: '满天星花束·温柔陪伴', shangpinfenlei: '满天星', price: 79.00, savescolume: 212, shangpinxiangqing: '适合表白、道歉、日常小惊喜。' },
        { id: 7, shangpinmingcheng: '白百合花球·婚礼款', shangpinfenlei: '百合', price: 299.00, savescolume: 75, shangpinxiangqing: '适合婚礼、庆典和正式布置。' },
        { id: 8, shangpinmingcheng: '雏菊小花束·自愈日常', shangpinfenlei: '雏菊', price: 88.00, savescolume: 120, shangpinxiangqing: '适合自己、朋友、办公桌和轻松日常。' }
    ].map(normalizeProduct);
}

async function loadCartCount() {
    try {
        var resp = await fetch(API_BASE + '/cart/list', { credentials: 'include', headers: getAuthHeaders() });
        var result = await resp.json();
        if (result.code === 0 && result.data) {
            var list = result.data.list || result.data.records || [];
            cartCount = list.length;
            _text('cartBadge', cartCount);
        }
    } catch (e) {}
}

function getBudgetRange(budget) {
    if (!budget) return null;
    if (budget === '500+') return { min: 500, max: Infinity };
    var parts = budget.split('-');
    if (parts.length !== 2) return null;
    return { min: parseInt(parts[0], 10) || 0, max: parseInt(parts[1], 10) || Infinity };
}

function matchesKeyword(product, keyword) {
    if (!keyword) return true;
    var text = [product.name, product.category, product.description].join(' ').toLowerCase();
    return text.indexOf(keyword.toLowerCase()) >= 0;
}

function calculateMatchScore(product, filters) {
    var score = 0;
    var categoryText = String(product.category || '');
    var nameText = String(product.name || '');
    var descriptionText = String(product.description || '');
    var searchable = (categoryText + ' ' + nameText + ' ' + descriptionText).toLowerCase();

    if (filters.keyword) {
        if (searchable.indexOf(filters.keyword.toLowerCase()) >= 0) score += 35;
    }

    if (filters.preference) {
        if (categoryText.indexOf(filters.preference) >= 0 || nameText.indexOf(filters.preference) >= 0) score += 40;
    }

    if (filters.occasion && occasionRules[filters.occasion]) {
        if (occasionRules[filters.occasion].some(function(item) { return searchable.indexOf(item.toLowerCase()) >= 0; })) score += 26;
    }

    if (filters.targetPerson && targetRules[filters.targetPerson]) {
        if (targetRules[filters.targetPerson].some(function(item) { return searchable.indexOf(item.toLowerCase()) >= 0; })) score += 24;
    }

    var budgetRange = getBudgetRange(filters.budget);
    if (budgetRange) {
        if (product.price >= budgetRange.min && product.price <= budgetRange.max) score += 18;
        else {
            var distance = 0;
            if (product.price < budgetRange.min) distance = budgetRange.min - product.price;
            if (product.price > budgetRange.max && budgetRange.max !== Infinity) distance = product.price - budgetRange.max;
            if (budgetRange.max === Infinity && product.price >= budgetRange.min) distance = 0;
            score += Math.max(0, 12 - Math.floor(distance / 50));
        }
    }

    score += Math.min(product.sales, 300) / 25;
    return score;
}

function buildFilterSummary(filters, list) {
    var parts = [];
    if (filters.keyword) parts.push('关键词“' + filters.keyword + '”');
    if (filters.occasion) parts.push('场景：' + filters.occasion);
    if (filters.budget) parts.push('预算：' + filters.budget.replace('+', ' 元以上'));
    if (filters.targetPerson) parts.push('对象：' + filters.targetPerson);
    if (filters.preference) parts.push('偏好：' + filters.preference);
    if (!parts.length) parts.push('当前为全量商品浏览');
    _text('filterSummary', parts.join(' · ') + '，共筛出 ' + list.length + ' 款花礼。');
}

function onFilterChange() {
    var filters = {
        keyword: _val('keyword').trim(),
        occasion: _val('occasion'),
        budget: _val('budget'),
        targetPerson: _val('targetPerson'),
        preference: _val('preference'),
        sortBy: _val('sortBy') || 'match_desc'
    };

    filteredProducts = currentProducts.map(function(product) {
        var cloned = Object.assign({}, product);
        cloned.matchScore = calculateMatchScore(cloned, filters);
        return cloned;
    }).filter(function(product) {
        if (!matchesKeyword(product, filters.keyword)) return false;
        if (filters.preference && String(product.category).indexOf(filters.preference) < 0 && String(product.name).indexOf(filters.preference) < 0) return false;
        var budgetRange = getBudgetRange(filters.budget);
        if (budgetRange) {
            if (budgetRange.max === Infinity) {
                if (product.price < budgetRange.min) return false;
            } else if (product.price < budgetRange.min || product.price > budgetRange.max) {
                return false;
            }
        }
        if (filters.occasion && occasionRules[filters.occasion]) {
            var occasionMatched = occasionRules[filters.occasion].some(function(item) {
                return (product.category + ' ' + product.name + ' ' + product.description).indexOf(item) >= 0;
            });
            if (!occasionMatched) return false;
        }
        if (filters.targetPerson && targetRules[filters.targetPerson]) {
            var targetMatched = targetRules[filters.targetPerson].some(function(item) {
                return (product.category + ' ' + product.name + ' ' + product.description).indexOf(item) >= 0;
            });
            if (!targetMatched) return false;
        }
        return true;
    });

    if (filters.sortBy === 'price_asc') filteredProducts.sort(function(a, b) { return a.price - b.price; });
    if (filters.sortBy === 'price_desc') filteredProducts.sort(function(a, b) { return b.price - a.price; });
    if (filters.sortBy === 'sales_desc') filteredProducts.sort(function(a, b) { return b.sales - a.sales; });
    if (filters.sortBy === 'newest') filteredProducts.sort(function(a, b) { return (b.id || 0) - (a.id || 0); });
    if (filters.sortBy === 'match_desc') filteredProducts.sort(function(a, b) { return b.matchScore - a.matchScore; });

    buildFilterSummary(filters, filteredProducts);
    renderProducts(filteredProducts);
    renderSmartRecommendation(filteredProducts, filters, false);
}

async function getAIRecommend() {
    var filters = {
        keyword: _val('keyword').trim(),
        occasion: _val('occasion'),
        budget: _val('budget'),
        targetPerson: _val('targetPerson'),
        preference: _val('preference')
    };

    _html('aiRecommendContent', '<div class="loading">AI 正在整理推荐理由...</div>');

    try {
        var resp = await fetch(API_BASE + '/api/agent/recommend', {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({
                occasion: filters.occasion,
                budget: filters.budget,
                preference: filters.preference,
                targetPerson: filters.targetPerson,
                keyword: filters.keyword
            })
        });
        var result = await resp.json();
        if (result.code === 0 && result.data && result.data.products && result.data.products.length) {
            renderRecommendationProducts(result.data.products, result.data.context || '已根据当前条件生成推荐解释。', filters, true);
            return;
        }
    } catch (e) {}

    renderSmartRecommendation(filteredProducts, filters, true);
}

function buildReasonText(filters, list) {
    var reasons = [];
    if (filters.occasion) reasons.push('场景偏向“' + filters.occasion + '”');
    if (filters.targetPerson) reasons.push('送礼对象是“' + filters.targetPerson + '”');
    if (filters.preference) reasons.push('偏好花卉为“' + filters.preference + '”');
    if (filters.budget) reasons.push('预算控制在“' + filters.budget.replace('+', ' 元以上') + '”');
    if (filters.keyword) reasons.push('关键词关注“' + filters.keyword + '”');
    if (!reasons.length) reasons.push('当前未限制条件，优先展示销量和适配度更好的花礼');
    if (!list.length) return '当前筛选条件较严格，没有匹配商品。建议放宽预算、对象或花种偏好后再试。';
    return '这不是重复推荐。左侧是筛选结果，右侧解释推荐依据：' + reasons.join('，') + '。以下优先展示综合匹配度更高的商品。';
}

function renderSmartRecommendation(list, filters, emphasizeRefresh) {
    var text = buildReasonText(filters, list);
    if (emphasizeRefresh) text = '已按当前筛选条件刷新。' + text;
    renderRecommendationProducts(list.slice(0, 5), text, filters, false);
}

function renderRecommendationProducts(products, text, filters, fromApi) {
    var normalizedProducts = (products || []).map(function(item) {
        return normalizeProduct({
            id: item.id,
            shangpinmingcheng: item.shangpinmingcheng || item.name,
            shangpinfenlei: item.shangpinfenlei || item.category,
            tupian: item.tupian || item.image,
            price: item.price,
            savescolume: item.savescolume || item.sales,
            shangpinxiangqing: item.shangpinxiangqing || item.description || item.reason
        });
    });

    if (!normalizedProducts.length) {
        _html('aiRecommendContent', '<div class="ai-reasoning">' + text + '</div><div class="empty" style="padding:16px 0;">暂无可推荐商品，请调整筛选条件。</div>');
        return;
    }

    var html = '<div class="ai-reasoning" style="line-height:1.8;color:#666;margin-bottom:14px;">' + text + '</div>';
    html += '<div style="margin-bottom:14px;padding:12px 14px;background:#fff7f8;border-radius:12px;color:#8a5a63;font-size:13px;">';
    html += fromApi ? '当前结果由接口推荐和本地规则共同校正。' : '当前结果由本地规则根据场景、对象、预算和花种偏好生成。';
    html += '</div><div class="recommend-products">';

    normalizedProducts.slice(0, 5).forEach(function(p, index) {
        var safeName = String(p.name || '').replace(/'/g, "\\'");
        var safeImage = String(p.tupian || '').replace(/'/g, "\\'");
        var tag = index === 0 ? '优先推荐' : '备选 ' + index;
        html += '<div class="recommend-item" onclick="viewDetail(' + p.id + ')" style="cursor:pointer;">' +
            '<img src="' + p.tupian + '" alt="' + (p.name || '') + '" onerror="this.onerror=null;this.src=\'' + p.fallbackImage + '\'">' +
            '<div class="info">' +
            '<span class="name">' + (p.name || '') + '</span>' +
            '<span style="display:inline-block;font-size:12px;color:#a56f79;background:#fff4f6;border-radius:10px;padding:2px 8px;margin:4px 0 6px;">' + tag + '</span>' +
            '<span class="price">¥' + p.price.toFixed(2) + '</span>' +
            '<span style="display:block;color:#888;font-size:12px;line-height:1.7;margin:6px 0 8px;">' + (p.category || '花礼') + '，' + (p.description || '适合当前筛选条件。').slice(0, 34) + '</span>' +
            '<button onclick="event.stopPropagation();addToCart(' + p.id + ',\'' + safeName + '\',\'' + safeImage + '\',' + p.price + ')">加入购物车</button>' +
            '</div></div>';
    });
    html += '</div>';
    _html('aiRecommendContent', html);
}

function renderProducts(list) {
    _text('resultCount', '共 ' + (list ? list.length : 0) + ' 款');
    if (!list || !list.length) {
        _html('productGrid', '<div class="loading" style="grid-column:1/-1;text-align:center;padding:40px;color:#888;">没有符合当前条件的商品，请调整搜索词、预算或花种偏好。</div>');
        return;
    }
    var html = '';
    list.forEach(function(p) {
        var price = parseFloat(p.price || 0) || 0;
        var image = p.tupian || p.fallbackImage || fallbackImageById(p.id);
        var fallback = p.fallbackImage || fallbackImageById(p.id);
        var safeName = String(p.name || '').replace(/'/g, "\\'");
        var safeImage = String(image || '').replace(/'/g, "\\'");
        html += '<div class="product-card">' +
            '<img src="' + image + '" alt="' + (p.name || '') + '" onclick="viewDetail(' + p.id + ')" onerror="this.onerror=null;this.src=\'' + fallback + '\'">' +
            '<div class="card-info">' +
            '<h4 onclick="viewDetail(' + p.id + ')" style="cursor:pointer;">' + (p.name || '') + '</h4>' +
            '<div class="category">' + (p.category || '') + '</div>' +
            '<div style="font-size:12px;color:#8d8d8d;line-height:1.7;min-height:34px;margin-bottom:8px;">' + String(p.description || '适合日常送礼和空间点缀。').slice(0, 32) + '</div>' +
            '<div class="price">¥' + price.toFixed(2) + '</div>' +
            '<div class="card-actions">' +
            '<button class="btn-cart" onclick="addToCart(' + p.id + ',\'' + safeName + '\',\'' + safeImage + '\',' + price + ')">加入购物车</button>' +
            '<button class="btn-buy" onclick="viewDetail(' + p.id + ')">查看详情</button>' +
            '</div></div></div>';
    });
    _html('productGrid', html);
}

function viewDetail(id) {
    goPage('/wangshangchaoshi/flower-wiki.html?flowerId=' + encodeURIComponent(id));
}

async function addToCart(id, name, image, price) {
    try {
        var result = await addToCartFlower(id, name, image, price);
        if (result) {
            loadCartCount();
        }
    } catch (e) {
        console.error('加入购物车失败:', e);
        alert('加入购物车失败，请稍后重试');
    }
}
