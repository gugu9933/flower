<template>
  <div class="register-page">
    <div class="register-panel">
      <h1 class="title">用户注册</h1>
      <el-form ref="form" :model="ruleForm" label-width="90px" class="register-form">
        <el-form-item label="用户名" v-if="tableName === 'yonghu'">
          <el-input v-model="ruleForm.yonghuming" autocomplete="off" />
        </el-form-item>
        <el-form-item label="密码" v-if="tableName === 'yonghu'">
          <el-input v-model="ruleForm.mima" autocomplete="off" show-password />
        </el-form-item>
        <el-form-item label="姓名" v-if="tableName === 'yonghu'">
          <el-input v-model="ruleForm.xingming" autocomplete="off" />
        </el-form-item>
        <el-form-item label="联系电话" v-if="tableName === 'yonghu'">
          <el-input v-model="ruleForm.lianxidianhua" autocomplete="off" />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" class="submit-btn" @click="register">注册</el-button>
          <el-button @click="$router.replace({ path: '/login' })">返回登录</el-button>
        </el-form-item>
      </el-form>
    </div>
  </div>
</template>

<script>
export default {
  data() {
    return {
      ruleForm: {},
      tableName: ''
    };
  },
  mounted() {
    this.tableName = this.$storage.get('loginTable') || 'yonghu';
  },
  methods: {
    register() {
      if (this.tableName === 'yonghu' && !this.ruleForm.yonghuming) {
        this.$message.error('请输入用户名');
        return;
      }
      if (this.tableName === 'yonghu' && !this.ruleForm.mima) {
        this.$message.error('请输入密码');
        return;
      }
      if (this.ruleForm.lianxidianhua && !this.$validate.isMobile(this.ruleForm.lianxidianhua)) {
        this.$message.error('联系电话格式不正确');
        return;
      }
      this.$http({
        url: `${this.tableName}/register`,
        method: 'post',
        data: this.ruleForm
      }).then(({ data }) => {
        if (data && data.code === 0) {
          this.$message({
            message: '注册成功',
            type: 'success',
            duration: 1200,
            onClose: () => this.$router.replace({ path: '/login' })
          });
        } else {
          this.$message.error((data && data.msg) || '注册失败');
        }
      });
    }
  }
};
</script>

<style lang="scss" scoped>
.register-page {
  min-height: 100vh;
  display: flex;
  align-items: center;
  justify-content: center;
  padding: 24px;
  background: linear-gradient(rgba(61, 36, 27, 0.35), rgba(61, 36, 27, 0.35)),
    url('/wangshangchaoshi/upload/real/tulip/tulip-6.jpg') center/cover no-repeat;
}

.register-panel {
  width: 440px;
  max-width: 100%;
  padding: 32px 28px;
  border-radius: 18px;
  background: rgba(255, 255, 255, 0.88);
  box-shadow: 0 18px 50px rgba(0, 0, 0, 0.18);
}

.title {
  margin: 0 0 24px;
  text-align: center;
  color: #7d3f31;
  font-size: 28px;
}

.register-form :deep(.el-input__inner) {
  height: 42px;
}

.submit-btn {
  min-width: 110px;
}
</style>
