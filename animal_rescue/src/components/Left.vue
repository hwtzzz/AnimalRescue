<template>
    <el-row style="height: 100%;">
        <el-col style="height: 100%;">
            <el-menu class="el-menu-vertical-demo" background-color="#545c64" router :default-active="this.$route.path">
                <el-submenu index="1">
                    <template slot="title">
                        <i class="el-icon-user-solid"></i>
                        <span style="color: white;">用户管理</span>
                    </template>
                    <el-menu-item index="/adminHome/user"><i class="el-icon-user-solid"></i>领养者管理</el-menu-item>
                    <el-menu-item index="/adminHome/admin"><i class="el-icon-s-custom"></i>管理员管理</el-menu-item>
                </el-submenu>
                <el-menu-item index="/adminHome/animal"><i class="el-icon-s-promotion"></i>动物管理</el-menu-item>
                <el-menu-item index="/adminHome/adopt"><i class="el-icon-s-check"></i>领养申请</el-menu-item>
                <el-menu-item index="/adminHome/volunteer"><i class="el-icon-s-promotion"></i>志愿者申请</el-menu-item>
                <el-menu-item index="/adminHome/notice"><i class="el-icon-message-solid"></i>公告管理</el-menu-item>
                <el-menu-item index="/adminHome/chat"><i class="el-icon-s-comment"></i>在线咨询</el-menu-item>
                <el-menu-item index="/adminHome/changePassword"><i class="el-icon-s-claim"></i>更改密码</el-menu-item>
            </el-menu>
        </el-col>
    </el-row>
</template>

<script>
export default {

    data() {
        return {
            userType: ''
        };
    },

    mounted() {

    },

    methods: {
    },
    created() {
        this.userType = localStorage.getItem("usertype")
    },

};
</script>

<style scoped>
.el-menu-vertical-demo {
    height: 100%;
}

.el-submenu {
    color: #FFFFFF;
    background-color: #2A303D !important;
}

.el-menu-item.is-active {
    color: #FFFFFF;
    background-color: #2A303D !important;
}

.el-menu-item {
    color: #FFFFFFDE;
}
</style>