<template>
  <div>
    <div class="app-wrapper">
      <!-- 头部区域 -->
      <el-container>
        <el-header style="background-color:#545c64;position: relative;border-bottom: 1px solid #b0a8b9;">
          <Header></Header>
        </el-header>
        <!-- 内容区域 -->
        <el-container>
          <el-aside width="200px" style="display: block;position: absolute;left: 0;top: 60px;bottom: 0;">
            <!--引入自定义左侧菜单栏-->
            <Left></Left>
          </el-aside>
          <el-main style="position: absolute;left: 200px;right: 0;top: 60px;bottom: 0;overflow-y: scroll;">
            <!--引入跳转路由-->
            <router-view></router-view>
          </el-main>
        </el-container>

      </el-container>
    </div>
  </div>
</template>
<script>
import Left from '@/components/Left.vue'
import Header from '@/components/Header.vue'
export default {
  name: 'SmartCommunityAdminHome',

  data() {
    return {

    };
  },

  mounted() {

  },

  methods: {

  },
  components: {
    Header,
    Left
  },
};
</script>
</script>
<style scoped>
.app-wrapper {
  width: 100%;
  height: 100%;
}
</style>