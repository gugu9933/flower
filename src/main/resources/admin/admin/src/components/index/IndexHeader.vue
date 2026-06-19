<template>
  <div class="navbar" :style="navbarStyle">
    <div class="title-menu">
      <el-image
        v-if="heads.headTitleImg"
        class="title-img"
        :src="heads.headTitleImgUrl"
        fit="cover"
      />
      <div class="title-name">{{ this.$project.projectName }}</div>
    </div>
    <div class="right-menu">
      <div class="user-info">{{ this.$storage.get('role') }} {{ this.$storage.get('adminName') }}</div>
      <div class="logout" @click="onIndexTap">返回前台</div>
      <div class="logout" @click="onLogout">退出登录</div>
    </div>
  </div>
</template>

<script>
export default {
  data() {
    return {
      heads: {
        headTitleImg: true,
        headTitleImgUrl: '/wangshangchaoshi/upload/real/sunflower/sunflower-3.jpg',
        headBgColor: '#4F4949',
        headHeight: '60px',
        headBoxShadow: '0 1px 6px #444'
      }
    };
  },
  computed: {
    navbarStyle() {
      return {
        backgroundColor: this.heads.headBgColor,
        height: this.heads.headHeight,
        boxShadow: this.heads.headBoxShadow,
        lineHeight: this.heads.headHeight
      };
    }
  },
  methods: {
    onLogout() {
      this.$storage.remove('Token');
      this.$router.replace({ name: 'login' });
    },
    onIndexTap() {
      window.location.href = `${this.$base.indexUrl}`;
    }
  }
};
</script>

<style lang="scss" scoped>
.navbar {
  position: relative;
  z-index: 111;
  width: 100%;
  padding: 0 34px;
  box-sizing: border-box;
}

.right-menu {
  position: absolute;
  right: 34px;
  top: 0;
  height: 100%;
  display: flex;
  align-items: center;
}

.user-info,
.logout {
  padding: 0 12px;
  font-size: 16px;
  color: rgba(153, 239, 237, 1);
}

.logout {
  cursor: pointer;
}

.logout:hover {
  background: rgba(247, 142, 142, 1);
  color: rgba(41, 42, 42, 1);
}

.title-menu {
  display: flex;
  align-items: center;
  height: 100%;
}

.title-img {
  width: 44px;
  height: 44px;
  border-radius: 22px;
  margin-right: 16px;
  box-shadow: 0 1px 6px #444;
}

.title-name {
  font-size: 24px;
  color: #fff;
  font-weight: 700;
}
</style>
