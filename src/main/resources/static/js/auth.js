// ============ 花语阁 - 统一认证HTTP请求工具 ============
var API_BASE = '/wangshangchaoshi';
var FlowerAuth = {
    // 获取认证headers
    headers: function() {
        var h = { 'Content-Type': 'application/json' };
        var token = '';
        if (typeof FlowerApp !== 'undefined' && typeof FlowerApp.syncFromStorage === 'function') {
            token = FlowerApp.syncFromStorage().token || '';
        }
        if (!token) {
            token = localStorage.getItem('flowerToken') || localStorage.getItem('Token') || localStorage.getItem('token') || '';
        }
        if (token) {
            h['token'] = token;
            h['Authorization'] = 'Bearer ' + token;
        }
        return h;
    },

    // GET请求
    get: async function(url) {
        var resp = await fetch(API_BASE + url, {
            credentials: 'include',
            headers: this.headers()
        });
        return await resp.json();
    },

    // POST请求
    post: async function(url, data) {
        var resp = await fetch(API_BASE + url, {
            method: 'POST',
            credentials: 'include',
            headers: this.headers(),
            body: JSON.stringify(data)
        });
        return await resp.json();
    }
};
