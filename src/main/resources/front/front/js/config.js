var projectName = '花语阁';

var swiper = {
    width: '100%',
    height: '400px',
    arrow: 'none',
    anim: 'default',
    interval: 2000,
    indicator: 'outside'
};

var centerMenu = [
    {
        name: '个人信息',
        url: './pages/yonghu/center.html'
    },
    {
        name: '我的订单',
        url: '/wangshangchaoshi/orders.html'
    },
    {
        name: '我的地址',
        url: './pages/shop-address/list.html'
    },
    {
        name: '我的收藏',
        url: './pages/storeup/list.html'
    },
    {
        name: '购物车',
        url: '/wangshangchaoshi/cart.html'
    }
];

var indexNav = [
    {
        name: '鲜花商城',
        url: './pages/shangpinxinxi/list.html'
    },
    {
        name: '智能选花',
        url: '/wangshangchaoshi/flower-select.html'
    },
    {
        name: '花卉排行',
        url: '/wangshangchaoshi/flower-rank.html'
    },
    {
        name: '花卉科普',
        url: '/wangshangchaoshi/flower-wiki.html'
    },
    {
        name: '花卉社区',
        url: '/wangshangchaoshi/flower-community.html'
    },
    {
        name: 'AI 助手',
        url: '/wangshangchaoshi/flower-ai-chat.html'
    },
    {
        name: 'AI 生图',
        url: '/wangshangchaoshi/flower-image-gen.html'
    },
    {
        name: '公告资讯',
        url: './pages/news/list.html'
    }
];

var adminurl = window.location.protocol + '//' + window.location.host + '/wangshangchaoshi/admin/admin/dist/index.html#/login';

var cartFlag = true;
var chatFlag = true;

var menu = [
    {
        tableName: 'users',
        roleName: '管理员',
        frontMenu: [
            {
                menu: '鲜花信息模块',
                child: [
                    {
                        tableName: 'shangpinxinxi',
                        menu: '鲜花信息列表',
                        buttons: ['查看']
                    }
                ]
            }
        ],
        backMenu: []
    },
    {
        tableName: 'yonghu',
        roleName: '用户',
        frontMenu: [
            {
                menu: '鲜花信息模块',
                child: [
                    {
                        tableName: 'shangpinxinxi',
                        menu: '鲜花信息列表',
                        buttons: ['查看']
                    }
                ]
            }
        ],
        backMenu: []
    }
];

var isAuth = function() {
    return false;
};

var isFrontAuth = function(tableName, key) {
    var role = localStorage.getItem('userTable') || localStorage.getItem('flowerUserTable') || 'yonghu';
    for (var i = 0; i < menu.length; i++) {
        if (menu[i].tableName !== role) continue;
        var frontMenu = menu[i].frontMenu || [];
        for (var j = 0; j < frontMenu.length; j++) {
            var child = frontMenu[j].child || [];
            for (var k = 0; k < child.length; k++) {
                if (child[k].tableName === tableName) {
                    var buttons = child[k].buttons || [];
                    return buttons.indexOf(key) !== -1;
                }
            }
        }
    }
    return false;
};
