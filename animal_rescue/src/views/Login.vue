<template>
    <div id="box">
        <div class="main">
            <div class="title">
                流浪动物救助平台
            </div>
            <div class="login">
                <div class="input">
                    <input type="text" placeholder="用户名" v-model="loginForm.username" maxlength="15">
                </div>
                <div class="input">
                    <input type="password" placeholder="密码" v-model="loginForm.password" maxlength="15">
                </div>
                <div class="mydict">
                    <div>
                        <label>
                            <input type="radio" name="radio" v-model="loginForm.role" value="user">
                            <span>领养者</span>
                        </label>
                        <label>
                            <input type="radio" name="radio" v-model="loginForm.role" value="admin">
                            <span>管理员</span>
                        </label>
                    </div>
                </div>
                <div class="button" @click="login">立即登录</div>
                <div class="register" @click="toRegister()">没有账号?去注册</div>
            </div>
        </div>
    </div>
</template>

<script>
import { userLogin } from "@/api/UserAPI.js";
import { adminLogin } from '@/api/AdminAPI.js'
import '../assets/style.less'
export default {
    name: 'Login',

    data() {
        return {
            loginForm: {
                username: '',
                password: '',
                role: ''
            }
        };
    },

    mounted() {

    },

    methods: {
        async login() {
            let a = this.loginForm
            if (a.username == '') {
                this.$message.error("请填写用户名!")
                return
            }
            if (a.password == '') {
                this.$message.error("请填写密码!")
                return
            }
            if (a.role == '') {
                this.$message.error("请选择角色!")
                return
            }
            //领养者登录
            if (a.role == "user") {
                let { data: res } = await userLogin(a.username, a.password)
                if (res.success) {
                    //登录成功将返回的用户信息放入浏览器
                    localStorage.setItem("user", JSON.stringify(res.result));
                    localStorage.setItem("usertype", "user");
                    //设置跳转
                    this.$router.push('/userHome')
                } else {
                    this.$message.error(res.msg)
                }
            }
            if (a.role == "admin") {
                let { data: res } = await adminLogin(a.username, a.password)
                if (res.success) {
                    //登录成功将返回的用户信息放入浏览器
                    localStorage.setItem("admin", JSON.stringify(res.result));
                    localStorage.setItem("usertype", "admin");
                    //设置跳转
                    this.$router.push('/adminHome')
                } else {
                    this.$message.error(res.msg)
                }
            }
        },
        toRegister() {
            //设置跳转
            this.$router.push('/register')
        }
    },
};
</script>
<style scoped>
.register {
    width: 100%;
    text-align: center;
    color: #ffffff;
    padding-top: 8px;
    cursor: pointer;
    font-weight: 600;
}

#box {
    background: url("../assets/bg.png") no-repeat center center fixed;
    width: 100%;
    height: 100%;
    position: fixed;
    background-size: 100% 100%;
}

.main {
    margin: 230px auto;
    position: relative;
    width: 700px;
    height: 470px;
    border-radius: 15px;
    background-color: rgba(255, 255, 255, 0.3);
}

.title {
    width: 100%;
    text-align: center;
    height: 160px;
    line-height: 180px;
    font-size: 35px;
    font-weight: 600;
    letter-spacing: 10px;
    font-family: dongman;
    color: #0089ba;
}

@keyframes fadeIn {
    0% {
        opacity: 0;
        transform: translateY(20px);
    }

    100% {
        opacity: 1;
        transform: translateY(0);
    }
}

.title {
    animation: fadeIn 3s ease forwards;
}

.login {
    margin: auto;
    width: 400px;
    height: 300px;
}

.login .head {
    font-size: 20px;
    text-align: center;
    margin-bottom: 20px;
}

.login .input {
    margin: auto;
    width: 360px;
}

.login input {
    box-sizing: border-box;
    width: 100%;
    height: 44px;
    padding-left: 10px;
    margin-bottom: 15px;
    border-radius: 8px;
    border: none;
    font-size: 14px;
    box-shadow: none;
}

.login input:focus {
    outline: none;
}

.login .button {
    background-color: #0089ba;
    color: #fff;
    margin: auto;
    margin-top: 25px;
    width: 340px;
    height: 40px;
    border: #0089ba 3.2px solid;
    border-radius: 15px;
    text-align: center;
    line-height: 40px;
    transition: all 0.6s ease;
    font-weight: 600;
    letter-spacing: 5px;
}

.login .button:hover {
    box-shadow: 0 0 10px 4px #0089ba;
    cursor: pointer;
}

.login .bottom {
    width: 100%;
    height: 20px;
    margin-top: 30px;
    text-align: center;
    font-size: 16px;
    font-size: 14px;
}

.login .bottom b {
    text-decoration: none;
    color: #0089ba;
    cursor: pointer;
}


:focus {
    outline: 0;
    border-color: #0089ba;
    box-shadow: 0 0 0 4px #b5c9fc;
}

.mydict div {
    display: flex;
    flex-wrap: wrap;
    margin-top: 0.5rem;
    justify-content: center;
}

.mydict input[type="radio"] {
    clip: rect(0 0 0 0);
    clip-path: inset(100%);
    height: 1px;
    overflow: hidden;
    position: absolute;
    white-space: nowrap;
    width: 1px;
}

.mydict input[type="radio"]:checked+span {
    box-shadow: 0 0 0 0.0625em #0089ba;
    background-color: #0089ba;
    z-index: 1;
    color: #ffffff;
}

label span {
    display: block;
    cursor: pointer;
    background-color: #fff;
    padding: 0.375em .75em;
    position: relative;
    margin-left: .0625em;
    box-shadow: 0 0 0 0.0625em #0089ba;
    letter-spacing: .05em;
    color: #3e4963;
    text-align: center;
    transition: background-color .5s ease;
}

label:first-child span {
    border-radius: .375em 0 0 .375em;
}

label:last-child span {
    border-radius: 0 .375em .375em 0;
}
</style>