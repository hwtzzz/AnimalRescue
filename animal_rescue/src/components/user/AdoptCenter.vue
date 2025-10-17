<template>
    <div class="store-page">
        <!-- 搜索栏 -->
        <div class="search-bar">
            <el-input v-model="searchKeyword" placeholder="搜索动物名称或昵称" prefix-icon="el-icon-search" clearable />
            <el-select v-model="filterStatus" placeholder="全部" class="filter-select">
                <el-option label="全部" value="all" />
                <el-option label="已注射疫苗" value="1" />
                <el-option label="未注射疫苗" value="2" />
            </el-select>
        </div>

        <!-- 门店列表 -->
        <div class="store-list">
            <el-row :gutter="20">
                <el-col v-for="animal in filteredStores" :key="animals.animalId" :xs="24" :sm="12" :md="8" :lg="6">
                    <div class="store-card">
                        <div class="store-image">
                            <img :src="animal.animalImage" alt="动物图片" />
                            <div class="status-tag" :class="animal.vaccine === 1 ? 'available' : 'sold'">
                                {{ animal.vaccine === 1 ? '已打疫苗' : '未打疫苗' }}
                            </div>
                        </div>
                        <div class="store-info">
                            <h3 class="store-name">{{ animal.animalName }}</h3>
                            <div style="display: flex;justify-content: space-between;align-items: center;">
                                <div class="store-price">昵称：{{ animal.nickName }}</div>
                                <div class="adoptBtn" @click="applyAdopt(animal.animalId)">申请领养</div>
                            </div>
                            <div style="display: flex;justify-content: space-between;">
                                <div class="store-address">体重：{{ animal.weight }}</div>
                                <div class="store-address">年龄：{{ animal.age }}岁</div>
                                <div class="store-address" v-if="animal.sex == 1">性别：公</div>
                                <div class="store-address" v-if="animal.sex == 2">性别：母</div>
                            </div>
                        </div>
                    </div>
                </el-col>
            </el-row>
        </div>
    </div>
</template>

<script>
import { getAnimalListNotAdopt } from '@/api/AnimalAPI.js';
import { applyAdopt } from '@/api/AdoptAPI.js'
export default {
    name: 'SmartCommunityStores',

    data() {
        return {
            searchKeyword: '',
            filterStatus: 'all',
            animals: [], // 从后端获取的数据
        };
    },
    computed: {
        filteredStores() {
            return this.animals.filter(animal => {
                const keywordMatch =
                    animal.animalName?.includes(this.searchKeyword) ||
                    animal.nickName?.includes(this.searchKeyword);
                const statusMatch =
                    this.filterStatus === 'all' ||
                    animal.vaccine.toString() === this.filterStatus;
                return keywordMatch && statusMatch;
            });
        }
    },
    mounted() {

    },

    methods: {
        async applyAdopt(animalId){
            let userId = JSON.parse(localStorage.getItem("user")).userId
            let {data:res} = await applyAdopt(animalId , userId);
            if (res.success) {
                this.$message.success("已提交领养申请!")
            }else{
                this.$message.error(res.msg)
            }
        }
    },
    async created() {
        let { data: res } = await getAnimalListNotAdopt()
        this.animals = res.result
    }
};
</script>
<style lang="less">
.adoptBtn {
    height: 30px;
    width: 80px;
    background-color: #ff9671;
    border-radius: 20px;
    color: white;
    font-size: 14px;
    text-align: center;
    line-height: 30px;
    cursor: pointer;
}

.store-page {
    padding: 20px;
    max-width: 1200px;
    margin: 0 auto;

    .search-bar {
        display: flex;
        gap: 15px;
        margin-bottom: 30px;

        .el-input {
            flex: 1;
        }

        .filter-select {
            width: 150px;
        }
    }

    .store-list {
        .store-card {
            background: white;
            border-radius: 12px;
            box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
            margin-bottom: 20px;
            overflow: hidden;
            transition: transform 0.3s;

            &:hover {
                transform: translateY(-5px);
            }

            .store-image {
                position: relative;
                height: 200px;

                img {
                    width: 100%;
                    height: 100%;
                    object-fit: cover;
                }

                .status-tag {
                    position: absolute;
                    top: 10px;
                    right: 10px;
                    padding: 6px 12px;
                    border-radius: 20px;
                    font-size: 12px;
                    color: white;

                    &.available {
                        background: #67C23A;
                    }

                    &.sold {
                        background: #F56C6C;
                    }
                }
            }

            .store-info {
                padding: 15px;

                .store-name {
                    font-size: 18px;
                    margin: 0 0 10px;
                    color: #303133;
                }

                .store-price {
                    color: #E6A23C;
                    font-weight: bold;
                    margin: 8px 0;
                }

                .store-address {
                    color: #606266;
                    font-size: 14px;
                }
            }
        }
    }
}
</style>