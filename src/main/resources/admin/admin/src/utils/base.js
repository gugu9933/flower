const base = {
    get() {
        return {
            url : window.location.protocol + "//" + window.location.host + "/wangshangchaoshi/",
            name: "wangshangchaoshi",
            // 退出到首页链接
            indexUrl: window.location.protocol + "//" + window.location.host + "/wangshangchaoshi/front/front/index.html"
        };
    },
    getProjectName(){
        return {
            projectName: "智能花卉选择平台"
        } 
    }
}
export default base
