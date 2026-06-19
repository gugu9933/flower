(function(window) {
    var BASE = '/wangshangchaoshi/upload/real/';
    var IMAGE_MAP = [
        { match: ['玫瑰', 'rose', '月季'], image: BASE + 'rose/rose-1.jpg' },
        { match: ['向日葵', 'sunflower'], image: BASE + 'sunflower/sunflower-1.jpg' },
        { match: ['郁金香', 'tulip'], image: BASE + 'tulip/tulip-1.jpg' },
        { match: ['雏菊', 'daisy'], image: BASE + 'daisy/daisy-1.jpg' },
        { match: ['蒲公英', 'dandelion'], image: BASE + 'dandelion/dandelion-1.jpg' },
        { match: ['牡丹', 'peony'], image: BASE + 'rose/rose-3.jpg' },
        { match: ['梅花', 'plum blossom'], image: BASE + 'dandelion/dandelion-2.jpg' },
        { match: ['桃花', 'peach blossom'], image: BASE + 'tulip/tulip-2.jpg' },
        { match: ['海棠', 'begonia'], image: BASE + 'daisy/daisy-2.jpg' },
        { match: ['玉兰', 'magnolia'], image: BASE + 'tulip/tulip-3.jpg' },
        { match: ['茉莉', 'jasmine'], image: BASE + 'daisy/daisy-3.jpg' },
        { match: ['山茶', 'camellia'], image: BASE + 'rose/rose-4.jpg' },
        { match: ['风信子', 'hyacinth'], image: BASE + 'tulip/tulip-4.jpg' },
        { match: ['百合', 'lily'], image: BASE + 'daisy/daisy-4.jpg' },
        { match: ['栀子', 'gardenia'], image: BASE + 'daisy/daisy-5.jpg' },
        { match: ['桂花', 'osmanthus'], image: BASE + 'dandelion/dandelion-3.jpg' }
    ];

    var FALLBACKS = [
        BASE + 'rose/rose-1.jpg',
        BASE + 'sunflower/sunflower-1.jpg',
        BASE + 'tulip/tulip-1.jpg',
        BASE + 'daisy/daisy-1.jpg',
        BASE + 'dandelion/dandelion-1.jpg',
        BASE + 'rose/rose-2.jpg',
        BASE + 'tulip/tulip-2.jpg',
        BASE + 'daisy/daisy-2.jpg',
        BASE + 'sunflower/sunflower-2.jpg',
        BASE + 'rose/rose-3.jpg'
    ];

    function normalizeText(value) {
        return String(value || '').toLowerCase().replace(/\s+/g, '');
    }

    function firstPart(value) {
        var text = String(value || '');
        return text.indexOf(',') >= 0 ? text.split(',')[0] : text;
    }

    function normalizeUploadPath(path) {
        var value = String(path || '').trim();
        if (!value) return '';
        if (value.indexOf('data:image/') === 0) return value;
        if (value.indexOf('http://') === 0 || value.indexOf('https://') === 0) return value;
        if (value.indexOf('/wangshangchaoshi/') === 0) return value;
        if (value.indexOf('/upload/') === 0) return '/wangshangchaoshi' + value;
        if (value.indexOf('upload/') === 0) return '/wangshangchaoshi/' + value;
        return value;
    }

    function getSearchText(product) {
        return normalizeText([
            product && product.shangpinmingcheng,
            product && product.name,
            product && product.title,
            product && product.flowerName,
            product && product.flower_name,
            product && product.shangpinfenlei,
            product && product.category,
            product && product.tags,
            product && product.summary,
            product && product.content,
            product && product.meaning,
            product && product.flowerLanguage,
            product && product.suitableOccasion
        ].filter(Boolean).join(' '));
    }

    function findMappedImage(product) {
        var text = getSearchText(product);
        for (var i = 0; i < IMAGE_MAP.length; i++) {
            var keys = IMAGE_MAP[i].match;
            for (var j = 0; j < keys.length; j++) {
                if (text.indexOf(normalizeText(keys[j])) >= 0) {
                    return IMAGE_MAP[i].image;
                }
            }
        }
        return '';
    }

    function isUsableImage(path) {
        var value = normalizeUploadPath(firstPart(path));
        if (!value) return false;
        if (value.indexOf('data:image/') === 0) return true;
        if (value.indexOf('/flower_svg/') >= 0 || value.indexOf('flower_svg/') >= 0) return false;
        if (value.indexOf('/upload/real/') >= 0) return true;
        return /\.(jpg|jpeg|png|gif|webp|bmp|svg)(\?.*)?$/i.test(value) || value.indexOf('/upload/') >= 0;
    }

    function pickFallbackById(id) {
        var num = parseInt(id, 10);
        if (!num || num < 1) return FALLBACKS[0];
        return FALLBACKS[(num - 1) % FALLBACKS.length];
    }

    function resolveFlowerImage(product) {
        var mapped = findMappedImage(product);
        var raw = product && (product.tupian || product.picture || product.image || product.img);
        var normalizedRaw = normalizeUploadPath(firstPart(raw));
        if (mapped) return mapped;
        if (isUsableImage(normalizedRaw)) return normalizedRaw;
        return pickFallbackById(product && (product.id || product.flowerId || product.flower_id));
    }

    function getFlowerImageFallback(product) {
        return findMappedImage(product) || pickFallbackById(product && (product.id || product.flowerId || product.flower_id));
    }

    window.resolveFlowerImage = resolveFlowerImage;
    window.getFlowerImageFallback = getFlowerImageFallback;
})(window);
