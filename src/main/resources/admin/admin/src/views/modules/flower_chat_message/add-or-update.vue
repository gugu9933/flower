<template>
  <div class="addEdit-block">
    <el-form ref="ruleForm" :model="ruleForm" label-width="90px" class="detail-form-content">
      <el-row>
        <el-col :span="12"><el-form-item label="会话ID"><el-input v-model="ruleForm.sessionId" :readonly="true"></el-input></el-form-item></el-col>
        <el-col :span="12"><el-form-item label="用户ID"><el-input v-model="ruleForm.userId" :readonly="true"></el-input></el-form-item></el-col>
      </el-row>
      <el-row>
        <el-col :span="12"><el-form-item label="消息类型"><el-input v-model="ruleForm.messageType" :readonly="true"></el-input></el-form-item></el-col>
      </el-row>
      <el-form-item label="消息内容"><el-input type="textarea" :rows="8" v-model="ruleForm.content" :readonly="true"></el-input></el-form-item>
      <el-form-item class="btn"><el-button class="btn-close" @click="back">返回</el-button></el-form-item>
    </el-form>
  </div>
</template>

<script>
export default {
  props: ['parent'],
  data() {
    return {
      type: '',
      ruleForm: { sessionId: '', userId: '', messageType: '', content: '' }
    }
  },
  methods: {
    init(id, type) { this.type = type || ''; if (id) this.info(id) },
    info(id) {
      this.$http({ url: `flower_chat_message/info/${id}`, method: 'get' }).then(({ data }) => {
        if (data && data.code === 0) this.ruleForm = data.data
        else this.$message.error(data.msg)
      })
    },
    back() { this.parent.showFlag = true; this.parent.addOrUpdateFlag = false }
  }
}
</script>
