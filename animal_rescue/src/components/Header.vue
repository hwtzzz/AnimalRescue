<template>
    <div class="headerBox">
        <div><span class="title">流浪动物救助平台</span></div>
        <div class="dropdown">
            <el-dropdown @command="handleCommand">
                <span class="el-dropdown-link">
                    {{ user.name }}<i class="el-icon-arrow-down el-icon--right"></i>
                </span>
                <el-dropdown-menu slot="dropdown">
                    <el-dropdown-item icon="el-icon-switch-button" command="loginOut">退出登录</el-dropdown-item>
                </el-dropdown-menu>
            </el-dropdown>
        </div>
    </div>
</template>

<style lang="less" scoped>
.headerBox {
    display: flex;
    justify-content: space-between;

    .dropdown {
        color: white;
        margin-top: 20px;
        margin-right: 20px;
    }

    .el-dropdown-link {
        color: white;
        margin-top: 50px;
        cursor: pointer;
    }

    .title {
        color: white;
        font-size: 22px;
        line-height: 60px;
        cursor: pointer;
        font-family: Verdana, Geneva, Tahoma, sans-serif;
    }

}
</style>

<script>
import '../assets/style.less'
export default {
    data() {
        return {
            user: ''
        };
    },
    mounted() {

    },
    methods: {
        toWelcome() {
            this.$message.success("跳转到欢迎页面!")
        },
        handleCommand(command) {
            if (command == 'loginOut') {
                this.$router.replace('/login')
                //登出清除localstorage内容
                localStorage.clear()
            }
        },
    },
    created() {
        if (localStorage.getItem("usertype") == 'user') {
            this.user = JSON.parse(localStorage.getItem("user"))
        }
        if (localStorage.getItem("usertype") == 'admin') {
            this.user = JSON.parse(localStorage.getItem("admin"))
        }
    }
};
</script>
<style lang="less" scoped>
.headerBox {
    display: flex;
    justify-content: space-between;

    .title {
        font-size: 25px;
        line-height: 60px;
        cursor: pointer;
        font-family: dongman;
    }

    .name {
        font-size: 20px;
    }

    .userInfo {
        // background-color: red;
        width: 200px;
        height: 100%;
    }
}
</style>