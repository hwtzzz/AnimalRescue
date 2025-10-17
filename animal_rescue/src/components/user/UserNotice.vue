<template>
    <div>

        <el-breadcrumb separator="/" style="height: 35px;" separator-class="el-icon-arrow-right">
            <el-breadcrumb-item :to="'/userHome/userIndex'">首页</el-breadcrumb-item>
            <el-breadcrumb-item>{{ this.$route.meta.title }}</el-breadcrumb-item>
        </el-breadcrumb>

        <div class="notice-container">
            <div class="notice-left">
                <img class="notice-image" :src="notice.image" alt="公告图片">
                <div class="notice-content">
                    <h2>{{ notice.title }}</h2>
                    <p>{{ notice.content }}</p>
                </div>
                <small class="notice-time">{{ notice.publishTime }}</small>
            </div>
            <div class="notice-list">
                <h3>公告列表</h3>
                <ul>
                    <li v-for="item in noticeList" :key="item.noticeId" @click="swichNotice(item.noticeId)">
                        <el-tooltip class="item" effect="dark" :content="item.title" placement="top">
                            <span>{{ item.title }}</span>
                        </el-tooltip>

                        <span class="notice-time">{{ item.publicTime }}</span>
                    </li>
                </ul>
            </div>
        </div>

    </div>
</template>

<script>
import { getNoticeList, getNoticeById } from '@/api/NoticeAPI.js';
export default {
    name: 'SmartCommunityNotice',

    data() {
        return {
            noticeList: [],
            notice: ''
        };
    },

    mounted() {

    },

    methods: {
        async swichNotice(noticeId) {
            let { data: res } = await getNoticeById(noticeId)
            this.notice = res.result
        }
    },
    async created() {
        let { data: res } = await getNoticeList()
        this.noticeList = res.result
        this.notice = this.noticeList[0]
    }
};
</script>
<style scoped>
body {
    font-family: 'Roboto', Arial, sans-serif;
    margin: 0;
    padding: 0;
    background-color: #f9f9f9;
    display: flex;
    justify-content: center;
    align-items: center;
    min-height: 100vh;
}

.notice-container {
    display: flex;
    margin: 40px auto;
    max-width: 1200px;
    width: 100%;
    height: 700px;
    background-color: #fff;
    border-radius: 12px;
    box-shadow: 0 4px 20px rgba(0, 0, 0, 0.1);
    overflow: hidden;
    transform: scale(1.1);
}

.notice-left {
    flex: 2;
    display: flex;
    flex-direction: column;
    align-items: center;
    justify-content: center;
    padding: 30px;
    background-color: #f0f4f8;
}

.notice-image {
    width: 100%;
    height: auto;
    max-height: 400px;
    border-radius: 12px;
    margin-bottom: 25px;
}

.notice-content {
    text-align: center;
    overflow: hidden;
    display: -webkit-box;
    -webkit-line-clamp: 5;
    line-clamp: 5;
    -webkit-box-orient: vertical;
}

.notice-content h2 {
    margin: 0;
    color: #007bff;
    font-size: 2em;
}

.notice-content p {
    color: #444;
    line-height: 1.6;
    margin: 0;
}

.notice-time {
    margin-top: 10px;
    color: #666;
    font-size: 0.9em;
}

.notice-list {
    flex: 1;
    background-color: #f7f7f7;
    padding: 30px;
    border-left: 1px solid #ccc;
}

.notice-list h3 {
    margin-top: 0;
    color: #007bff;
    font-size: 1.7em;
    position: sticky;
    top: 0;
    background-color: #f7f7f7;
    z-index: 1;
    padding-bottom: 10px;
}

.notice-list ul {
    list-style: none;
    padding: 0;
    max-height: 450px;
    overflow-y: auto;
}

.notice-list li {
    margin-bottom: 15px;
    padding: 15px;
    background-color: #fff;
    border-radius: 8px;
    box-shadow: 0 2px 10px rgba(0, 0, 0, 0.05);
    transition: background-color 0.3s, transform 0.3s;
    display: flex;
    justify-content: space-between;
    align-items: center;
    cursor: pointer;
}

.notice-list li:hover {
    background-color: #e3f2fd;
    transform: translateY(-3px);
}

.notice-list li span:first-child {
    flex: 1;
    white-space: nowrap;
    overflow: hidden;
    text-overflow: ellipsis;
    margin-right: 10px;
}

.notice-time {
    font-size: 0.9em;
    color: #888;
}
</style>