<template>
    <div id="box">
        <div class="main">
            <div class="title">
                注册
            </div>
            <div class="login">
                <div class="input">
                    <input type="text" placeholder="用户名" v-model="registerForm.username" maxlength="15">
                </div>
                <div class="input">
                    <input type="text" placeholder="姓名" v-model="registerForm.name" maxlength="10">
                </div>
                <div class="input">
                    <input type="number" placeholder="年龄" v-model="registerForm.age" maxlength="3">
                </div>
                <div class="input">
                    <input type="number" placeholder="电话" v-model="registerForm.phone" maxlength="11">
                </div>
                <div class="input">
                    <input type="text" placeholder="身份证号" v-model="registerForm.cardId" maxlength="18">
                </div>
                <div class="input">
                    <input type="text" placeholder="地址" v-model="registerForm.address" maxlength="30">
                </div>
                <div class="input">
                    <div class="input">
                        <div class="mydict">
                            <div>
                                <label>
                                    <input type="radio" name="sex" value="1" v-model="registerForm.sex">
                                    <span>男</span>
                                </label>
                                <label>
                                    <input type="radio" name="sex" value="2" v-model="registerForm.sex">
                                    <span>女</span>
                                </label>
                            </div>
                        </div>
                    </div>
                </div>
                <div class="button" @click="register()">注册</div>
                <div class="register" @click="toLogin()">已有账号?去登录</div>
            </div>
        </div>
    </div>
</template>

<script>
import { register } from "@/api/UserAPI.js";
import '../assets/style.less'
export default {
    name: 'Login',

    data() {
        return {
            registerForm: {
                username: '',
                name: '',
                age: '',
                phone: '',
                cardId: '',
                address: '',
                sex: ''
            }
        };
    },

    mounted() {

    },

    methods: {
        async register() {
            let a = this.registerForm
            let isEmpty = this.$infoRule(a)
            if (isEmpty == true) {
                this.$message.error("注册信息不完整!")
                return;
            }
            if (a.username.length > 12 || a.username.length < 6) {
                this.$message.error("用户名长度只能在6~12")
                return;
            }
            if (a.age > 100 || a.username < 0) {
                this.$message.error("年龄不合法!")
                return;
            }
            if (!/^1[3-9]\d{9}$/.test(a.phone)) {
                this.$message.error("请输入有效的手机号码!")
                return;
            }
            if (a.cardId.length != 18) {
                this.$message.error("请输入有效的身份证号!")
                return;
            }
            let { data: res } = await register(a)
            if (res.success) {
                this.$message.success("注册成功请登录")
                this.$router.push('/login')
                return
            } else {
                this.$message.error(res.message)
            }
        },
        toLogin() {
            this.$router.push('/login')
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
    margin: 100px auto;
    position: relative;
    width: 700px;
    height: 700px;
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