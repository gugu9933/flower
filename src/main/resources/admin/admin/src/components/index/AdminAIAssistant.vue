<template>
  <div class="admin-ai-assistant">
    <!-- 悬浮按钮 -->
    <el-button
      class="ai-float-btn"
      type="primary"
      circle
      @click="toggleChat"
    >
      🌺
    </el-button>

    <!-- 对话窗口 -->
    <el-card v-if="showChat" class="ai-chat-panel">
      <div slot="header" class="chat-header">
        <span>🌺 花小助·管理版</span>
        <el-button type="text" @click="toggleChat" style="color:#fff;font-size:18px;">✕</el-button>
      </div>

      <!-- 快捷指令 -->
      <div class="quick-actions">
        <el-tag
          v-for="cmd in quickCommands"
          :key="cmd"
          @click="sendQuick(cmd)"
          effect="plain"
          size="small"
          style="cursor:pointer;margin:2px;"
        >{{ cmd }}</el-tag>
      </div>

      <!-- 消息列表 -->
      <div class="message-list" ref="msgList">
        <div
          v-for="(msg, i) in messages"
          :key="i"
          :class="['message', msg.role]"
        >
          <div class="content" v-html="msg.content"></div>
        </div>
        <div v-if="loading" class="message assistant">
          <div class="content">正在思考...</div>
        </div>
      </div>

      <!-- 输入框 -->
      <div class="input-area">
        <el-input
          v-model="inputText"
          placeholder="输入您的问题..."
          @keyup.enter.native="sendMessage"
          size="small"
        />
        <el-button type="primary" size="small" @click="sendMessage" style="background:#E8849B;border-color:#E8849B;">发送</el-button>
      </div>
    </el-card>
  </div>
</template>

<script>
export default {
  name: 'AdminAIAssistant',
  data() {
    return {
      showChat: false,
      inputText: '',
      messages: [
        {
          role: 'assistant',
          content: '您好！我是花小助·管理版<br>我可以帮您：<br>• 分析销售数据<br>• 回答系统操作问题<br>• 查看库存预警<br>请问有什么可以帮您的？'
        }
      ],
      loading: false,
      sessionId: 'admin_' + Date.now(),
      quickCommands: ['📊 今日销售概况', '📦 待处理订单', '⚠️ 库存预警', '📈 本周趋势', '🏆 热门花卉TOP10']
    }
  },
  methods: {
    toggleChat() {
      this.showChat = !this.showChat;
      if (this.showChat) {
        this.$nextTick(() => {
          this.scrollToBottom();
        });
      }
    },
    sendQuick(cmd) {
      this.inputText = cmd;
      this.sendMessage();
    },
    async sendMessage() {
      const message = this.inputText.trim();
      if (!message) return;
      this.messages.push({ role: 'user', content: message });
      this.inputText = '';
      this.loading = true;
      this.$nextTick(() => this.scrollToBottom());

      try {
        const token = this.$storage.get('Token');
        const resp = await fetch(this.$storage.get('baseUrl') || '/wangshangchaoshi', {
          method: 'POST',
          headers: {
            'Content-Type': 'application/json',
            'Token': token || ''
          }
        });
        // Use the admin agent API
        const apiUrl = (this.$storage.get('baseUrl') || '') + '/api/admin/agent/chat';
        const result = await this.$http({
          url: '/api/admin/agent/chat',
          method: 'post',
          data: { message: message, sessionId: this.sessionId }
        });
        if (result && result.data && result.data.code === 0) {
          const reply = result.data.data.reply || '抱歉，我没有理解您的问题。';
          this.messages.push({ role: 'assistant', content: reply.replace(/\n/g, '<br>') });
        } else {
          this.messages.push({ role: 'assistant', content: '抱歉，AI服务暂时不可用。' });
        }
      } catch (e) {
        console.error('AI助手请求失败:', e);
        this.messages.push({ role: 'assistant', content: '抱歉，AI服务暂时不可用。<br>您可以在系统中查看相关数据。' });
      }
      this.loading = false;
      this.$nextTick(() => this.scrollToBottom());
    },
    scrollToBottom() {
      const el = this.$refs.msgList;
      if (el) {
        el.scrollTop = el.scrollHeight;
      }
    }
  }
};
</script>

<style lang="scss" scoped>
.admin-ai-assistant {
  position: fixed;
  right: 24px;
  bottom: 24px;
  z-index: 9999;
}

.ai-float-btn {
  width: 56px;
  height: 56px;
  font-size: 24px;
  background: linear-gradient(135deg, #E8849B, #D4738A) !important;
  border: none !important;
  box-shadow: 0 4px 16px rgba(232, 132, 155, 0.4);
  transition: transform 0.3s;
}
.ai-float-btn:hover {
  transform: scale(1.1);
}

.ai-chat-panel {
  position: absolute;
  right: 0;
  bottom: 70px;
  width: 380px;
  height: 520px;
  border-radius: 12px;
  box-shadow: 0 8px 32px rgba(0,0,0,0.15);
  display: flex;
  flex-direction: column;
}

.chat-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  background: linear-gradient(135deg, #E8849B, #D4738A);
  color: #fff;
  padding: 8px 16px;
  border-radius: 12px 12px 0 0;
  margin: -20px -20px 0 -20px;
  font-size: 15px;
  font-weight: 600;
}

.quick-actions {
  padding: 8px 0;
  border-bottom: 1px solid #f0f0f0;
  margin-bottom: 8px;
}

.message-list {
  flex: 1;
  overflow-y: auto;
  padding: 8px 0;
  margin-bottom: 8px;
}

.message {
  margin-bottom: 12px;
  display: flex;
}
.message.user {
  justify-content: flex-end;
}
.message.user .content {
  background: #E8849B;
  color: #fff;
  border-radius: 12px 12px 0 12px;
  max-width: 75%;
}
.message.assistant .content {
  background: #f5f5f5;
  color: #333;
  border-radius: 12px 12px 12px 0;
  max-width: 75%;
}
.content {
  padding: 10px 14px;
  font-size: 13px;
  line-height: 1.6;
  word-break: break-word;
}

.input-area {
  display: flex;
  gap: 8px;
  border-top: 1px solid #f0f0f0;
  padding-top: 8px;
}
</style>