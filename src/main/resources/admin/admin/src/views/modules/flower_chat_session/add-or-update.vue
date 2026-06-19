<template>
  <div class="addEdit-block">
    <el-form ref="ruleForm" :model="ruleForm" label-width="90px" class="detail-form-content">
      <el-row>
        <el-col :span="12"><el-form-item label="会话标题"><el-input v-model="ruleForm.sessionTitle" :readonly="true"></el-input></el-form-item></el-col>
        <el-col :span="12"><el-form-item label="用户ID"><el-input v-model="ruleForm.userId" :readonly="true"></el-input></el-form-item></el-col>
      </el-row>
      <el-form-item class="btn"><el-button class="btn-close" @click="back">返回</el-button></el-form-item>
    </el-form>
  </div>
</template>

<script>
export default {
  props: ['parent'],
  data() {
    return { ruleForm: { sessionTitle: '', userId: '' } }
  },
  methods: {
    init(id) { if (id) this.info(id) },
    info(id) {
      this.$http({ url: `flower_chat_session/info/${id}`, method: 'get' }).then(({ data }) => {
        if (data && data.code === 0) this.ruleForm = data.data
        else this.$message.error(data.msg)
      })
    },
    back() { this.parent.showFlag = true; this.parent.addOrUpdateFlag = false }
  }
}
</script>
