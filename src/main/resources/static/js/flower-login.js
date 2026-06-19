// Unified frontend auth helpers for the flower storefront.
(function(window) {
    var STORAGE_KEYS = {
        token: ['flowerToken', 'Token', 'token'],
        userId: ['flowerUserId', 'userid', 'userId'],
        userTable: ['flowerUserTable', 'userTable', 'sessionTable'],
        userName: ['flowerUserName', 'username', 'adminName']
    };

    var dialogOpen = false;
    var pendingCallbacks = [];

    function readFirst(keys) {
        for (var i = 0; i < keys.length; i++) {
            var local = localStorage.getItem(keys[i]);
            if (local) return local;
            var session = sessionStorage.getItem(keys[i]);
            if (session) return session;
        }
        return '';
    }

    function writeAll(keys, value) {
        var finalValue = value || '';
        for (var i = 0; i < keys.length; i++) {
            localStorage.setItem(keys[i], finalValue);
            sessionStorage.setItem(keys[i], finalValue);
        }
    }

    function removeAll(keys) {
        for (var i = 0; i < keys.length; i++) {
            localStorage.removeItem(keys[i]);
            sessionStorage.removeItem(keys[i]);
        }
    }

    function withTimeout(promise, timeoutMs) {
        return Promise.race([
            promise,
            new Promise(function(_, reject) {
                setTimeout(function() {
                    reject(new Error('request timeout'));
                }, timeoutMs);
            })
        ]);
    }

    function flushCallbacks() {
        var callbacks = pendingCallbacks.slice();
        pendingCallbacks = [];
        callbacks.forEach(function(callback) {
            if (typeof callback === 'function') {
                callback();
            }
        });
    }

    function closeLoginDialog() {
        var dialog = document.getElementById('flowerLoginDialog');
        if (dialog) {
            dialog.remove();
        }
        dialogOpen = false;
    }

    function syncUiHooks() {
        try {
            if (typeof updateLoginStatus === 'function') updateLoginStatus();
        } catch (e) {}
        try {
            if (typeof updateCartBadge === 'function') updateCartBadge();
        } catch (e) {}
        try {
            if (window.top && window.top !== window && typeof window.top.updateLoginStatus === 'function') {
                window.top.updateLoginStatus();
            }
        } catch (e) {}
        try {
            if (window.top && window.top !== window && typeof window.top.updateCartBadge === 'function') {
                window.top.updateCartBadge();
            }
        } catch (e) {}
    }

    function normalizeProductArgs(args) {
        if (!args.length) return null;
        if (args.length === 1 && args[0] && typeof args[0] === 'object') {
            return args[0];
        }
        return {
            id: args[0],
            shangpinmingcheng: args[1] || '',
            picture: args[2] || '',
            price: args[3] || 0,
            buynumber: args[4] || 1
        };
    }

    var FlowerApp = {
        token: '',
        userId: '',
        userTable: 'yonghu',
        userName: '',

        syncFromStorage: function() {
            this.token = readFirst(STORAGE_KEYS.token);
            this.userId = readFirst(STORAGE_KEYS.userId);
            this.userTable = readFirst(STORAGE_KEYS.userTable) || 'yonghu';
            this.userName = readFirst(STORAGE_KEYS.userName);
            if (this.token) writeAll(STORAGE_KEYS.token, this.token);
            if (this.userId) writeAll(STORAGE_KEYS.userId, this.userId);
            if (this.userTable) writeAll(STORAGE_KEYS.userTable, this.userTable);
            if (this.userName) writeAll(STORAGE_KEYS.userName, this.userName);
            return {
                token: this.token,
                userId: this.userId,
                userTable: this.userTable,
                userName: this.userName
            };
        },

        isLoggedIn: function() {
            var auth = this.syncFromStorage();
            return !!auth.token && !!auth.userId;
        },

        persistLogin: function(payload) {
            this.token = payload.token || '';
            this.userId = payload.userId ? String(payload.userId) : '';
            this.userTable = payload.userTable || 'yonghu';
            this.userName = payload.userName || '';
            writeAll(STORAGE_KEYS.token, this.token);
            writeAll(STORAGE_KEYS.userId, this.userId);
            writeAll(STORAGE_KEYS.userTable, this.userTable);
            writeAll(STORAGE_KEYS.userName, this.userName);
        },

        authHeaders: function(extraHeaders) {
            var headers = extraHeaders ? Object.assign({}, extraHeaders) : {};
            var auth = this.syncFromStorage();
            if (auth.token) {
                headers.token = auth.token;
                headers.Authorization = 'Bearer ' + auth.token;
            }
            return headers;
        },

        authFetch: function(url, options) {
            options = options || {};
            options.credentials = 'include';
            options.headers = this.authHeaders(options.headers || {});
            return fetch(url, options);
        },

        fetchJson: async function(url, options) {
            var response = await this.authFetch(url, options);
            return await response.json();
        },

        login: async function(account, password) {
            var body = 'username=' + encodeURIComponent(account)
                + '&lianxidianhua=' + encodeURIComponent(account)
                + '&password=' + encodeURIComponent(password);
            var loginResponse = await withTimeout(fetch('/wangshangchaoshi/yonghu/login', {
                method: 'POST',
                credentials: 'include',
                headers: {
                    'Content-Type': 'application/x-www-form-urlencoded; charset=UTF-8'
                },
                body: body
            }), 10000);
            var loginData = await loginResponse.json();
            if (!loginData || loginData.code !== 0 || !loginData.token) {
                return {
                    ok: false,
                    msg: (loginData && loginData.msg) || '用户名或密码不正确'
                };
            }

            this.persistLogin({
                token: loginData.token,
                userId: loginData.userId || loginData.userid || '',
                userTable: 'yonghu',
                userName: account
            });

            try {
                var sessionResponse = await withTimeout(this.authFetch('/wangshangchaoshi/yonghu/session'), 6000);
                var sessionData = await sessionResponse.json();
                if (sessionData && sessionData.code === 0 && sessionData.data) {
                    this.persistLogin({
                        token: loginData.token,
                        userId: sessionData.data.id || loginData.userId || '',
                        userTable: 'yonghu',
                        userName: sessionData.data.yonghuming || sessionData.data.lianxidianhua || account
                    });
                }
            } catch (e) {}

            syncUiHooks();
            return { ok: true };
        },

        logout: function(triggerUi) {
            this.token = '';
            this.userId = '';
            this.userTable = 'yonghu';
            this.userName = '';
            removeAll(STORAGE_KEYS.token);
            removeAll(STORAGE_KEYS.userId);
            removeAll(STORAGE_KEYS.userTable);
            removeAll(STORAGE_KEYS.userName);
            pendingCallbacks = [];
            closeLoginDialog();
            if (triggerUi !== false) {
                syncUiHooks();
            }
        }
    };

    function showLoginDialog(callback) {
        if (typeof callback === 'function') {
            pendingCallbacks.push(callback);
        }
        if (FlowerApp.isLoggedIn()) {
            closeLoginDialog();
            flushCallbacks();
            return;
        }
        if (dialogOpen) {
            return;
        }
        dialogOpen = true;

        var dialog = document.createElement('div');
        dialog.id = 'flowerLoginDialog';
        dialog.style.cssText = 'position:fixed;inset:0;background:rgba(0,0,0,0.45);display:flex;align-items:center;justify-content:center;z-index:10000;padding:16px;';
        dialog.innerHTML = '' +
            '<div style="width:min(420px,100%);background:#fff;border-radius:18px;box-shadow:0 24px 60px rgba(0,0,0,0.18);padding:28px;position:relative;">' +
            '<button id="flowerLoginClose" type="button" style="position:absolute;top:12px;right:14px;border:none;background:none;font-size:24px;color:#999;cursor:pointer;">&times;</button>' +
            '<h3 style="margin:0 0 8px;color:#E8849B;font-size:24px;">用户登录</h3>' +
            '<p style="margin:0 0 18px;color:#777;font-size:14px;">登录后可点赞、评论、加入购物车和提交订单。</p>' +
            '<label style="display:block;margin-bottom:12px;">' +
            '<span style="display:block;font-size:13px;color:#666;margin-bottom:6px;">用户名或手机号</span>' +
            '<input id="flowerLoginPhone" type="text" autocomplete="username" placeholder="请输入用户名或手机号" style="width:100%;padding:12px 14px;border:1px solid #ead7cf;border-radius:12px;outline:none;box-sizing:border-box;">' +
            '</label>' +
            '<label style="display:block;margin-bottom:18px;">' +
            '<span style="display:block;font-size:13px;color:#666;margin-bottom:6px;">密码</span>' +
            '<input id="flowerLoginPassword" type="password" autocomplete="current-password" placeholder="请输入密码" style="width:100%;padding:12px 14px;border:1px solid #ead7cf;border-radius:12px;outline:none;box-sizing:border-box;">' +
            '</label>' +
            '<button id="flowerLoginSubmit" type="button" style="width:100%;padding:12px 16px;border:none;border-radius:999px;background:linear-gradient(135deg,#E8849B,#D4738A);color:#fff;font-size:16px;font-weight:600;cursor:pointer;">登录</button>' +
            '<div id="flowerLoginTip" style="min-height:20px;margin-top:12px;font-size:13px;color:#999;text-align:center;">测试账号示例：13823888881 / 111</div>' +
            '</div>';
        document.body.appendChild(dialog);

        function resetSubmit(text) {
            var submitButton = document.getElementById('flowerLoginSubmit');
            if (!submitButton) return;
            submitButton.disabled = false;
            submitButton.textContent = text || '登录';
        }

        function setTip(message, color) {
            var tip = document.getElementById('flowerLoginTip');
            if (tip) {
                tip.style.color = color || '#999';
                tip.textContent = message;
            }
        }

        document.getElementById('flowerLoginClose').onclick = function() {
            closeLoginDialog();
        };

        dialog.addEventListener('click', function(event) {
            if (event.target === dialog) {
                closeLoginDialog();
            }
        });

        document.getElementById('flowerLoginPassword').addEventListener('keydown', function(event) {
            if (event.key === 'Enter') {
                document.getElementById('flowerLoginSubmit').click();
            }
        });

        document.getElementById('flowerLoginSubmit').onclick = async function() {
            var account = document.getElementById('flowerLoginPhone').value.trim();
            var password = document.getElementById('flowerLoginPassword').value.trim();
            if (!account || !password) {
                setTip('请填写用户名和密码', '#d04c6f');
                return;
            }
            var submitButton = document.getElementById('flowerLoginSubmit');
            submitButton.disabled = true;
            submitButton.textContent = '登录中...';
            setTip('正在验证登录状态...', '#777');
            try {
                var result = await FlowerApp.login(account, password);
                if (result.ok) {
                    setTip('登录成功', '#2d8a53');
                    closeLoginDialog();
                    syncUiHooks();
                    flushCallbacks();
                } else {
                    resetSubmit('登录');
                    setTip(result.msg || '登录失败，请重试', '#d04c6f');
                }
            } catch (error) {
                resetSubmit('登录');
                setTip('登录失败，请稍后重试', '#d04c6f');
            }
        };
    }

    function requireLogin(callback) {
        if (FlowerApp.isLoggedIn()) {
            if (typeof callback === 'function') {
                callback();
            }
            return true;
        }
        showLoginDialog(callback);
        return false;
    }

    async function addToCartFlower() {
        var product = normalizeProductArgs(arguments);
        if (!product) {
            alert('商品信息不完整');
            return false;
        }
        var retry = function() {
            addToCartFlower(product);
        };
        if (!FlowerApp.isLoggedIn()) {
            showLoginDialog(retry);
            return false;
        }
        var payload = {
            tablename: 'shangpinxinxi',
            goodid: Number(product.id),
            goodname: product.shangpinmingcheng || product.goodname || product.name || '',
            picture: product.picture || product.img || '',
            buynumber: Number(product.buynumber || 1),
            price: Number(product.price || 0)
        };
        var result = await FlowerApp.fetchJson('/wangshangchaoshi/cart/add', {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json'
            },
            body: JSON.stringify(payload)
        });
        if (result.code === 0) {
            syncUiHooks();
            alert(result.msg || '已加入购物车');
            return true;
        }
        if (result.code === 401) {
            showLoginDialog(retry);
            return false;
        }
        alert(result.msg || '加入购物车失败');
        return false;
    }

    FlowerApp.syncFromStorage();

    window.FlowerApp = FlowerApp;
    window.showLoginDialog = showLoginDialog;
    window.requireLogin = requireLogin;
    window.addToCartFlower = addToCartFlower;
    window.getAuthHeaders = function(extraHeaders) {
        return FlowerApp.authHeaders(extraHeaders || { 'Content-Type': 'application/json' });
    };
})(window);
