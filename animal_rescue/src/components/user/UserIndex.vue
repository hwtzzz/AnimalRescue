<template>
    <div>

        <!-- Hero 区域 -->
        <section class="hero">
            <h1>欢迎来到流浪动物救助平台</h1>
            <p>携手救助流浪动物，让爱温暖每一个生命角落</p>
        </section>

        <!-- 主要内容区域 -->
        <div class="content">
            <!-- 宣传图片部分 -->
            <section class="section">
                <h2>平台宠物一览</h2>
                <div class="imageListBox">

                    <div class="card" v-for="i in animalList" :style="{
                        backgroundImage: `url(${i.animalImage})`,
                        backgroundSize: 'cover', // 这将使背景图片保持其宽高比并覆盖整个容器
                        backgroundPosition: 'center', // 这将背景图片定位在容器的中心
                        backgroundRepeat: 'no-repeat' // 确保背景图片不重复
                    }">
                        <svg viewBox="0 0 24 24" xmlns="">
                            <path>
                            </path>
                        </svg>
                        <div class="card__content">
                            <p class="card__title">{{ "种类：" + i.animalName }}
                            </p>
                            <p class="card__description">{{ "昵称：" + i.nickName | ellipsis }}</p>
                            <p class="card__description">{{ "年龄：" + i.age }}</p>
                            <p class="card__description">{{ "体重：" + i.weight }}</p>
                            <p class="card__description" v-if="i.sex == 1">性别：男</p>
                            <p class="card__description" v-else>性别：女</p>
                        </div>
                    </div>

                </div>
            </section>
        </div>

        <!-- 底部 -->
        <footer>
            <p>&copy; 2025 流浪动物救助平台 | 联系我们：1008611 </p>
        </footer>
    </div>
</template>
<script>
import { getAnimalList } from '@/api/AnimalAPI.js';
export default {
    name: 'SmartCommunityUserIndex',

    data() {
        return {
            animalList: [],
            phone: ''
        };
    },
    filters: {
        ellipsis(value) {
            if (!value) return '';
            if (value.length > 90) {
                return value.slice(0, 100) + '...'
            }
            return value
        }
    },
    mounted() {

    },

    methods: {

    },
    async created() {
        let { data: res } = await getAnimalList()
        this.animalList = res.result
    }
};
</script>
<style scoped>
.imageListBox {
    width: 100%;
    display: flex;
    flex-direction: row;
    justify-content: space-between;
}

.card {
    position: relative;
    width: 300px;
    height: 200px;
    /* background-size: cover; */
    /* 或者使用 'contain' */
    /* background-position: center; */
    /* 图片居中显示 */
    /* background-repeat: no-repeat; */

    /* 不重复背景图片 */
    /* display: flex; */
    /* align-items: center; */
    /* justify-content: center; */
    border-radius: 10px;
    overflow: hidden;
    transition: all 0.6s cubic-bezier(0.23, 1, 0.320, 1);
}

.card svg {
    width: 48px;
    fill: #333;
    transition: all 0.6s cubic-bezier(0.23, 1, 0.320, 1);
}

.card:hover {
    transform: rotate(-5deg) scale(1.1);
    box-shadow: 0 10px 20px rgba(0, 0, 0, 0.2);
}

.card__content {
    position: absolute;
    top: 50%;
    left: 50%;
    transform: translate(-50%, -50%) rotate(-45deg);
    width: 100%;
    height: 100%;
    padding: 20px;
    box-sizing: border-box;
    background-color: #fff;
    opacity: 0;
    transition: all 0.6s cubic-bezier(0.23, 1, 0.320, 1);
}

.card:hover .card__content {
    transform: translate(-50%, -50%) rotate(0deg);
    opacity: 1;
}

.card__title {
    margin: 0;
    font-size: 24px;
    color: #333;
    font-weight: 700;
}

.card__description {
    margin: 10px 0 0;
    font-size: 14px;
    color: #777;
    line-height: 1.4;
}

.card:hover svg {
    scale: 0;
    transform: rotate(-45deg);
}

/* 基本样式设置 */
body {
    margin: 0;
    padding: 0;
    font-family: 'Arial', sans-serif;
    background: #f0f4f8;
    color: #333;
}

h1,
h2,
h3 {
    margin: 0;
}

/* Hero区域背景 */
.hero {
    /* 替换为您想要的背景图 */
    background-size: cover;
    background-position: center;
    color: white;
    padding: 5rem 2rem;
    text-align: center;
    height: 500px;
    display: flex;
    flex-direction: column;
    justify-content: center;
    position: relative;
}

.hero h1 {
    font-size: 3rem;
    margin-bottom: 1rem;
    animation: fadeIn 2s ease-out;
}

.hero p {
    font-size: 1.2rem;
    margin-bottom: 2rem;
    animation: fadeIn 2s ease-out;
    animation-delay: 1s;
}

/* 图片和动画 */
.content {
    padding: 3rem 2rem;
    display: flex;
    flex-direction: column;
}

/* 社区宣传部分 */
.section {
    margin-bottom: 3rem;
}

.section h2 {
    font-size: 2rem;
    color: #007bff;
    margin-bottom: 1rem;
}

.section img {
    width: 100%;
    height: auto;
    border-radius: 8px;
    transition: transform 0.3s ease;
}

.section img:hover {
    transform: scale(1.05);
}

/* 手风琴效果 */
.accordion {
    background-color: #f1f1f1;
    border-radius: 5px;
    margin: 2rem 0;
}

.accordion-item {
    border-bottom: 1px solid #ccc;
}

.accordion-item:last-child {
    border-bottom: none;
}

.accordion-header {
    background: linear-gradient(to right, #f7c4fc, #b5d3f1);
    color: black;
    padding: 1rem;
    cursor: pointer;
    font-size: 1.2rem;
    text-align: left;
    border: none;
    width: 100%;
    display: block;
}

.accordion-content {
    padding: 1rem;
    background-color: rgba(199, 197, 197, 0.1);
    ;
    display: none;
    font-size: 1rem;
    color: #555;
}

.accordion-content.active {
    display: block;
}

/* 动画效果 */
@keyframes fadeIn {
    from {
        opacity: 0;
    }

    to {
        opacity: 1;
    }
}

/* 底部 */
footer {
    background: linear-gradient(to right, #f7c4fc, #b5d3f1);
    color: white;
    padding: 2rem;
    text-align: center;
}

/* 响应式布局 */
@media (max-width: 768px) {
    .hero h1 {
        font-size: 2.5rem;
    }

    .hero p {
        font-size: 1rem;
    }
}
</style>