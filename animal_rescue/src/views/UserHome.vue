<template>
  <div>
    <el-container>
      <el-header style="height: 60px;">
        <div class="title">流浪动物救助平台</div>
        <el-menu :default-active="this.$route.path" class="el-menu-demo" mode="horizontal" @select="handleSelect"
          background-color="transparent" text-color="#4B4453" active-text-color="#fff">
          <el-menu-item index="/userHome/userIndex">主页</el-menu-item>
          <el-menu-item index="/userHome/adoptCenter">领养中心</el-menu-item>
          <el-menu-item index="/userHome/adopted">已救助动物</el-menu-item>
          <el-menu-item index="/userHome/chat">在线咨询</el-menu-item>
          <el-menu-item index="/userHome/recruitment">志愿者招募</el-menu-item>
          <el-menu-item index="/userHome/userNotice">平台公告</el-menu-item>
          <el-menu-item index="/userHome/changePassword">更改密码</el-menu-item>
          <el-menu-item index="/userHome/updateMyInfo">个人信息</el-menu-item>
        </el-menu>
        <template>
          <el-popconfirm title="确定要退出系统吗?" @confirm='handleConfirm'>
            <el-button type="text" style="color: white;" slot="reference">退出系统</el-button>
          </el-popconfirm>
        </template>
      </el-header>
      <el-main style="position: absolute;left: 0;right: 0;top: 50px;bottom: 0;">
        <router-view></router-view>
      </el-main>
    </el-container>
  </div>
</template>

<script>
export default {
  name: 'AnimalRescueUserHome',

  data() {
    return {

    };
  },

  mounted() {

  },

  methods: {
    handleSelect(key, keyPath) {
      this.$router.push(key)
    },
    handleConfirm() {
      //登出清除localstorage内容
      localStorage.removeItem('user')
      localStorage.removeItem('usertype')
      this.$router.push('/login')
    }
  },
};
</script>

<style scoped>
.title {
  color: white;
  font-size: 25px;
  line-height: 60px;
  cursor: pointer;
  font-family: test;
}

.el-header {
  height: 60px;
  background: linear-gradient(to right, #f7c4fc, #b5d3f1);
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.el-main {
  background: linear-gradient(to right, #f7c4fc, #b5d3f1);
}

.el-menu-item:hover {

  background-color: rgb(242, 240, 252, 0.5) !important;

}
</style>