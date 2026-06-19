<template>
  <div class="loginIn" :style="pageStyle">
    <div :class="panelClass" class="panelMask">
      <el-form class="login-form" label-position="left" :label-width="'0px'">
        <div class="title-container">
          <h3 class="title">花卉商城后台管理系统</h3>
        </div>

        <el-form-item :class="'style' + 1">
          <span class="svg-container"><svg-icon icon-class="user" /></span>
          <el-input placeholder="请输入用户名" name="username" type="text" v-model="rulesForm.username" />
        </el-form-item>

        <el-form-item :class="'style' + 1">
          <span class="svg-container"><svg-icon icon-class="password" /></span>
          <el-input placeholder="请输入密码" name="password" type="password" v-model="rulesForm.password" />
        </el-form-item>

        <el-form-item label="角色" prop="loginInRole" class="role">
          <el-radio
            v-for="item in menus"
            v-if="item.hasBackLogin === '是'"
            :key="item.roleName"
            v-model="rulesForm.role"
            :label="item.roleName"
          >{{ item.roleName }}</el-radio>
        </el-form-item>

        <el-button type="primary" @click="login()" class="loginInBt">登录</el-button>
      </el-form>
    </div>
  </div>
</template>

<script>
import menu from '@/utils/menu'

export default {
  data() {
    return {
      rulesForm: {
        username: '',
        password: '',
        role: ''
      },
      menus: [],
      tableName: ''
    }
  },
  computed: {
    panelClass() {
      return 'left center'
    },
    pageStyle() {
      return {
        backgroundImage: 'url(/wangshangchaoshi/upload/real/rose/rose-6.jpg)'
      }
    }
  },
  mounted() {
    this.menus = menu.list()
  },
  created() {
    this.setInputColor()
  },
  methods: {
    setInputColor() {
      this.$nextTick(() => {
        document.querySelectorAll('.loginIn .el-input__inner').forEach((el) => {
          el.style.backgroundColor = 'rgba(255, 255, 255, 1)'
          el.style.color = 'rgba(51, 51, 51, 1)'
          el.style.height = '44px'
          el.style.lineHeight = '44px'
          el.style.borderRadius = '4px'
        })
        setTimeout(() => {
          document.querySelectorAll('.loginIn .role .el-radio__label').forEach((el) => {
            el.style.color = '#fff'
          })
        }, 300)
      })
    },
    buildLoginRequest() {
      if (this.tableName === 'yonghu') {
        return {
          url: `${this.tableName}/login?username=${encodeURIComponent(this.rulesForm.username)}&lianxidianhua=${encodeURIComponent(this.rulesForm.username)}&password=${encodeURIComponent(this.rulesForm.password)}`,
          method: 'post'
        }
      }
      return {
        url: `${this.tableName}/login?username=${encodeURIComponent(this.rulesForm.username)}&password=${encodeURIComponent(this.rulesForm.password)}`,
        method: 'post'
      }
    },
    login() {
      if (!this.rulesForm.username) {
        this.$message.error('请输入用户名')
        return
      }
      if (!this.rulesForm.password) {
        this.$message.error('请输入密码')
        return
      }
      if (!this.rulesForm.role) {
        this.$message.error('请选择登录角色')
        return
      }
      const match = this.menus.find((item) => item.roleName === this.rulesForm.role)
      this.tableName = match ? match.tableName : ''
      if (!this.tableName) {
        this.$message.error('未找到角色对应的登录入口')
        return
      }
      const requestConfig = this.buildLoginRequest()
      this.$http(requestConfig).then(({ data }) => {
        if (data && data.code === 0) {
          this.$storage.set('Token', data.token)
          this.$storage.set('role', this.rulesForm.role)
          this.$storage.set('sessionTable', this.tableName)
          this.$storage.set('adminName', this.rulesForm.username)
          this.$router.replace({ path: '/index/' })
        } else {
          this.$message.error((data && data.msg) || '登录失败')
        }
      }).catch(() => {
        this.$message.error('登录请求失败，请检查后端服务是否启动')
      })
    }
  }
}
</script>

<style lang="scss" scoped>
.loginIn {
  min-height: 100vh;
  position: relative;
  background-repeat: no-repeat;
  background-position: center center;
  background-size: cover;
}

.panelMask {
  position: absolute;
  top: 0;
  height: 100%;
  width: 360px;
  background-color: rgba(208, 163, 140, 0.53);
}

.panelMask.left {
  left: 50%;
  transform: translateX(-50%);
}

.login-form {
  width: 100%;
  padding: 80px 32px 32px;
}

.title-container {
  margin-bottom: 28px;
}

.title {
  color: rgba(255, 255, 255, 1);
  text-align: center;
  font-size: 28px;
}

.svg-container {
  color: rgba(238, 238, 238, 1);
  line-height: 44px;
  margin-right: 8px;
}

.loginInBt {
  padding: 0;
  font-size: 16px;
  border-radius: 4px;
  height: 44px;
  line-height: 44px;
  width: 100%;
}
</style>
