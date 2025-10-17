<template>
    <div class="container">
        <section class="hero-section">
            <div class="hero-content">
                <h1>给流浪的生命一个温暖的家</h1>
                <p class="subtitle">
                    每一双渴望的眼睛都值得被温柔以待，每一次微弱的呼救都值得被认真倾听。<br>
                    加入我们，成为改变它们命运的光，用爱心编织希望的庇护所。
                </p>
                <button class="cta-button" @click="joinVolunteer()">立即加入志愿者行列</button>
            </div>
        </section>

        <div class="gallery-grid">
            <div class="gallery-item">
                <img src="http://127.0.0.1:8686/image/1.jpg" alt="志愿者照顾狗狗">
            </div>
            <div class="gallery-item">
                <img src="http://127.0.0.1:8686/image/2.jpg" alt="被救助的小猫">
            </div>
            <div class="gallery-item">
                <img src="http://127.0.0.1:8686/image/3.png" alt="动物医疗救助">
            </div>
        </div>

        <div class="quote-section">
            <p>"在这个世界上，每一个生命都值得被温柔以待。<br>
                你的一个选择，可能改变一个小生命的整个未来。"</p>
        </div>
    </div>
</template>

<script>
import { addVolunteer } from "@/api/VolunteerAPI.js";
export default {
    name: 'AnimalRescueRecruitment',

    data() {
        return {

        };
    },

    mounted() {

    },

    methods: {
        async joinVolunteer(){
            let user = JSON.parse(localStorage.getItem("user"))
            if (user.volunteer == 1) {
                this.$message.success("您已经是志愿者了，感谢您的支持!")
                return;
            }
            let {data:res} = await addVolunteer(user.userId)
            if (res.success) {
                this.$message.success("已提交志愿者申请!")
                return
            }else{
                this.$message.error(res.msg)
            }
        }
    },
};
</script>

<style lang="less" scoped>
body {
    background: linear-gradient(135deg, #f5f7fa 0%, #c3cfe2 100%);
}

.container {
    max-width: 1200px;
    margin: 0 auto;
}

.hero-section {
    position: relative;
    height: 80vh;
    border-radius: 20px;
    overflow: hidden;
    box-shadow: 0 10px 30px rgba(0, 0, 0, 0.2);
    display: flex;
    align-items: center;
    justify-content: center;
    flex-direction: column;
    text-align: center;
    color: white;
}

.hero-content {
    max-width: 800px;
    padding: 2rem;
}

h1 {
    font-size: 3.5rem;
    padding-bottom: 30px;
    color:#ff9671;
}

.subtitle {
    font-size: 1.5rem;
    margin-bottom: 2rem;
    line-height: 1.6;
}

.cta-button {
    background: var(--primary-color);
    color: white;
    padding: 1.2rem 3rem;
    border: none;
    border-radius: 30px;
    font-size: 1.2rem;
    cursor: pointer;
    transition: all 0.3s ease;
    box-shadow: 0 5px 15px rgba(255, 107, 107, 0.4);
    text-transform: uppercase;
    letter-spacing: 1px;
    background-color: #ff9671;
}

.cta-button:hover {
    transform: translateY(-3px);
    box-shadow: 0 8px 25px rgba(220, 52, 52, 0.8);
    background: #FF5252;
}

.gallery-grid {
    display: grid;
    grid-template-columns: repeat(auto-fit, minmax(250px, 1fr));
    gap: 1.5rem;
    margin-top: 3rem;
}

.gallery-item {
    border-radius: 15px;
    overflow: hidden;
    transition: transform 0.3s ease;
    position: relative;
}

.gallery-item:hover {
    transform: translateY(-5px);
}

.gallery-item img {
    width: 100%;
    height: 200px;
    object-fit: cover;
}

.quote-section {
    margin: 4rem 0;
    padding: 2rem;
    border-radius: 15px;
    box-shadow: 0 5px 20px rgba(0, 0, 0, 0.1);
    text-align: center;
    font-style: italic;
    font-size: 1.2rem;
    color: var(--dark-color);
}

@media (max-width: 768px) {
    h1 {
        font-size: 2.5rem;
    }

    .subtitle {
        font-size: 1.2rem;
    }
}
</style>