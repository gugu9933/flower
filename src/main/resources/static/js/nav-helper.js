/**
 * 花语阁 - 统一导航辅助函数
 * ==========================================
 * 所有页面必须使用此函数进行导航跳转，确保统一的导航体验。
 * 整个应用只有一个主导航栏（主站index.html中的导航栏）。
 * 子页面通过fetch加载到主站content区域，不保留独立导航栏。
 * 如果用户直接访问子页面URL，会被重定向到主站。
 */

var MAIN_INDEX = '/wangshangchaoshi/front/front/index.html';

/**
 * 统一导航跳转函数
 * @param {string} url - 目标页面URL（相对于主站或绝对路径）
 * 所有页面跳转都应通过此函数，确保在同一个导航栏下运行
 */
function navTo(url) {
    if (typeof navPage === 'function') {
        navPage(url);
        return;
    }

    try {
        if (window.top !== window.self && typeof window.top.navPage === 'function') {
            window.top.navPage(url);
            return;
        }
    } catch (e) {
    }

    var encodedUrl = encodeURIComponent(url);
    window.location.href = MAIN_INDEX + '?page=' + encodedUrl;
}

/**
 * 页面初始化时调用 - 检测是否在独立访问模式
 * 如果子页面被直接访问，自动重定向到主站
 * @param {string} [redirectUrl] - 可选的重定向目标URL，默认使用当前页面路径
 */
function initPageNavigation(redirectUrl) {
    if (typeof navPage === 'function') return;
    try {
        if (window.top !== window.self && typeof window.top.navPage === 'function') return;
    } catch (e) {}

    var targetUrl = redirectUrl || window.location.pathname + window.location.search;
    if (targetUrl.indexOf('/wangshangchaoshi/') === -1) {
        targetUrl = '/wangshangchaoshi' + (targetUrl.indexOf('/') === 0 ? targetUrl : '/' + targetUrl);
    }
    var encodedUrl = encodeURIComponent(targetUrl);
    window.location.replace(MAIN_INDEX + '?page=' + encodedUrl);
}

/**
 * 获取当前认证请求头
 * @returns {Object} 包含token和Content-Type的headers对象
 */
function getAuthHeaders() {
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
}

/**
 * 通用跳转函数（兼容旧页面中的goPage调用）
 * @param {string} url - 目标URL
 */
function goPage(url) {
    navTo(url);
}
