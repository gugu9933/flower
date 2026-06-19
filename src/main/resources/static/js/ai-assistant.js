// ============ AI助手交互逻辑（全局增强版） ============
var aiSessionId = 'session_' + Date.now();

function toggleAIChat() {
    var win = document.getElementById('aiChatWindow');
    if (!win) {
        // 如果当前页面没有AI窗口，跳转首页
        window.location.href = '/wangshangchaoshi/front/front/index.html';
        return;
    }
    win.style.display = win.style.display === 'none' || !win.style.display ? 'flex' : 'none';
}

function appendMessage(role, content) {
    var container = document.getElementById('aiMessages');
    if (!container) return '';
    var msgDiv = document.createElement('div');
    var id = 'msg_' + Date.now();
    msgDiv.id = id;
    msgDiv.className = 'ai-msg ' + role;
    msgDiv.innerHTML = '<div class="ai-msg-content">' + content + '</div>';
    container.appendChild(msgDiv);
    container.scrollTop = container.scrollHeight;
    return id;
}

function updateMessage(id, content) {
    var el = document.getElementById(id);
    if (el) {
        el.querySelector('.ai-msg-content').innerHTML = content;
    }
}

// 知识库本地回复（AI不可用时的备用方案）
function getLocalReply(message) {
    var msg = message.toLowerCase();
    if (msg.indexOf('玫瑰') >= 0 || msg.indexOf('rose') >= 0) {
        return '🌹 **玫瑰**是爱情与浪漫的经典象征。\n\n**红玫瑰**：热烈的爱情\n**粉玫瑰**：初恋、感动\n**白玫瑰**：纯洁、尊敬\n\n我们有多款玫瑰花束，价格从99元到299元不等。建议搭配满天星，更添浪漫感~';
    }
    if (msg.indexOf('百合') >= 0 || msg.indexOf('lily') >= 0) {
        return '🌷 **百合花**象征纯洁与高雅。\n\n常见品种有白百合、粉百合、香水百合等。百合适合在婚礼、探望病人等场合赠送。价格从128元起。';
    }
    if (msg.indexOf('康乃馨') >= 0 || msg.indexOf('carnation') >= 0) {
        return '💐 **康乃馨**是母爱的象征！\n\n红色康乃馨代表爱与关怀，粉色康乃馨代表母爱。母亲节送康乃馨是最经典的选择。价格从88元起。';
    }
    if (msg.indexOf('向日葵') >= 0 || msg.indexOf('sunflower') >= 0) {
        return '🌻 **向日葵**代表阳光、希望和忠诚。\n\n非常适合毕业季、朋友生日等场合。花语：入目无他人，四下皆是你。价格从68元起。';
    }
    if (msg.indexOf('养护') >= 0 || msg.indexOf('保养') >= 0) {
        return '🌿 **鲜花养护小贴士：**\n\n1. 收到花后及时剪根（45度斜剪）\n2. 去除浸入水中的叶片\n3. 每天换水，保持水质清洁\n4. 远离水果和阳光直射\n5. 可加少量鲜花保鲜剂\n\n这样可以让花期延长3-5天哦~';
    }
    if (msg.indexOf('配送') >= 0 || msg.indexOf('快递') >= 0 || msg.indexOf('送货') >= 0) {
        return '🚚 **配送说明：**\n\n我们支持全国主要城市配送，同城3小时达！\n\n配送时间：9:00-21:00\n配送费用：满199元免运费\n\n可通过订单页面实时查看配送状态~';
    }
    if (msg.indexOf('推荐') >= 0 || msg.indexOf('选花') >= 0 || msg.indexOf('送花') >= 0) {
        return '🌸 让我来帮您选花！\n\n请告诉我：\n1. **赠送场合**（表白、生日、探望等）\n2. **预算范围**\n3. **偏好花种**\n\n或者直接去"智能选花"页面，AI会帮您精准匹配~';
    }
    if (msg.indexOf('订单') >= 0) {
        return '📦 您可以在"我的订单"页面查看所有订单。\n\n如果您已登录，订单页面会展示您的订单列表和状态。\n\n有什么具体的订单问题吗？';
    }
    if (msg.indexOf('你好') >= 0 || msg.indexOf('hello') >= 0) {
        return '您好！我是花小助🌺\n\n您的智能花卉助手，可以帮您：\n• 根据场合推荐合适的鲜花\n• 查询花卉知识与花语\n• 解答养护问题\n• 查询订单和配送信息\n\n请问有什么可以帮您的？';
    }
    return '感谢您的咨询！🌺\n\n关于"' + (message.length > 20 ? message.substring(0,20)+'...' : message) + '"，建议您：\n\n• 访问"智能选花"页面获取精准推荐\n• 查看"花卉科普"了解更多知识\n• 联系客服获取帮助\n\n您也可以换个方式描述您的问题，我会尽力帮您~';
}

async function sendAIMessage() {
    var input = document.getElementById('aiInput');
    if (!input) return;
    var message = input.value.trim();
    if (!message) return;

    appendMessage('user', message);
    input.value = '';

    var loadingId = appendMessage('assistant', '正在思考...');

    try {
        var resp = await fetch('/wangshangchaoshi/api/agent/chat', {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({ message: message, sessionId: aiSessionId })
        });
        var result = await resp.json();
        if (result.code === 0 && result.data && result.data.reply) {
            var reply = result.data.reply;
            updateMessage(loadingId, reply.replace(/\n/g, '<br>'));
            aiSessionId = result.data.sessionId || aiSessionId;
        } else {
            // 使用本地知识库回复
            updateMessage(loadingId, getLocalReply(message).replace(/\n/g, '<br>'));
        }
    } catch (e) {
        // 使用本地知识库作为后备
        updateMessage(loadingId, getLocalReply(message).replace(/\n/g, '<br>'));
    }
}