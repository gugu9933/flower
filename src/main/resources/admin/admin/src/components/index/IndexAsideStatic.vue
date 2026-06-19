<template>
  <el-aside class="index-aside" height="100vh" width="210px">
    <div class="index-aside-inner menulist" style="height: 100%">
      <div
        v-for="item in menuList"
        :key="item.roleName"
        v-if="role === item.roleName"
        class="menulist-item"
        style="height: 100%; background-color: #988181"
      >
        <el-menu
          mode="vertical"
          :unique-opened="true"
          class="el-menu-demo"
          style="height: 100%"
          background-color="#988181"
          text-color="#111010"
          active-text-color="#99EFED"
          default-active="0"
        >
          <el-menu-item index="0" :style="menulistBorderBottom" @click="menuHandler('')">
            <i class="el-icon-s-home" />首页
          </el-menu-item>
          <el-submenu :index="'1'" :style="menulistBorderBottom">
            <template slot="title">
              <i class="el-icon-user-solid" />
              <span>个人中心</span>
            </template>
            <el-menu-item index="1-1" @click="menuHandler('updatePassword')">修改密码</el-menu-item>
            <el-menu-item index="1-2" @click="menuHandler('center')">个人信息</el-menu-item>
          </el-submenu>
          <el-submenu
            v-for="(menu, index) in item.backMenu"
            :key="menu.menu"
            :index="String(index + 2)"
            :style="menulistBorderBottom"
          >
            <template slot="title">
              <i :class="icons[index % icons.length]" />
              <span>{{ menu.menu }}</span>
            </template>
            <el-menu-item
              v-for="(child, sort) in menu.child"
              :key="sort"
              :index="`${index + 2}-${sort}`"
              @click="menuHandler(child.tableName)"
            >{{ child.menu }}</el-menu-item>
          </el-submenu>
        </el-menu>
      </div>
    </div>
  </el-aside>
</template>

<script>
import menu from '@/utils/menu';

export default {
  data() {
    return {
      menuList: [],
      role: '',
      icons: [
        'el-icon-s-cooperation',
        'el-icon-s-order',
        'el-icon-s-platform',
        'el-icon-s-promotion',
        'el-icon-s-ticket',
        'el-icon-s-comment',
        'el-icon-s-finance',
        'el-icon-s-data',
        'el-icon-s-check',
        'el-icon-menu'
      ],
      menulistBorderBottom: {
        borderBottomWidth: '1px',
        borderBottomStyle: 'solid',
        borderBottomColor: '#ccc'
      }
    };
  },
  mounted() {
    this.menuList = menu.list();
    this.role = this.$storage.get('role');
  },
  methods: {
    menuHandler(name) {
      this.$router.push('/' + name);
    }
  }
};
</script>

<style lang="scss" scoped>
.index-aside {
  position: relative;
  overflow: hidden;
}

.index-aside-inner {
  height: 100%;
  margin-right: -17px;
  margin-bottom: -17px;
  overflow: scroll;
  overflow-x: hidden !important;
  padding-top: 60px;
  box-sizing: border-box;
}

.index-aside-inner:focus {
  outline: none;
}

.el-menu {
  border: 0;
}
</style>
