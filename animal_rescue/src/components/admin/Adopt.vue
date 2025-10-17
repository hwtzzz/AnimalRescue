<template>
    <div>
        <!-- 面包屑 -->
        <el-breadcrumb separator="/" style="height: 35px;" separator-class="el-icon-arrow-right">
            <el-breadcrumb-item :to="'/home'">首页</el-breadcrumb-item>
            <el-breadcrumb-item>{{ this.$route.meta.title }}</el-breadcrumb-item>
        </el-breadcrumb>

        <!-- 搜索内容 -->
        <el-select v-model="apply" placeholder="申请状态" style="width: 200px;" clearable>
            <el-option v-for="item in options" :key="item.value" :label="item.label" :value="item.value">
            </el-option>
        </el-select>
        <el-button type="primary" icon="el-icon-search" @click="search" style="margin-left: 10px;">搜索</el-button>

        <!-- excel导出 -->
        <el-button type="primary" style="margin-left: 20px;" @click="exportExcelSelect"
            icon="el-icon-folder-add">导出Excel文件</el-button>
        <!--excel导出预览弹窗表格-->
        <el-dialog title="表格保存预览" width="70%" :visible.sync="selectWindow">
            <el-table :data="selectData" id="selectTable" height="380px">
                <el-table-column prop="name" label="申请人">
                </el-table-column>
                <el-table-column prop="phone" label="电话">
                </el-table-column>
                <el-table-column prop="age" label="年龄">
                </el-table-column>
                <el-table-column prop="cardId" label="身份证号">
                </el-table-column>
                <el-table-column prop="sex" label="申请人性别">
                    <template slot-scope="scope">
                        <el-tag v-if="scope.row.sex == 1">男</el-tag>
                        <el-tag type="danger" v-if="scope.row.sex == 2">女</el-tag>
                    </template>
                </el-table-column>
                <el-table-column prop="volunteer" label="是否为志愿者">
                    <template slot-scope="scope">
                        <el-tag v-if="scope.row.volunteer == 1">是</el-tag>
                        <el-tag type="danger" v-if="scope.row.volunteer == 3">不是</el-tag>
                    </template>
                </el-table-column>
                <el-table-column prop="animalName" label="动物名">
                </el-table-column>
                <el-table-column prop="nickName" label="动物昵称">
                </el-table-column>
                <el-table-column prop="apply" label="申请状态">
                    <template slot-scope="scope">
                        <el-tag v-if="scope.row.apply == 1">申请中</el-tag>
                        <el-tag type="danger" v-if="scope.row.apply == 2">申请通过</el-tag>
                        <el-tag type="success" v-if="scope.row.apply == 3">申请未通过</el-tag>
                    </template>
                </el-table-column>
            </el-table>
            <div slot="footer" class="dialog-footer">
                <el-button type="primary" @click="exportExcel">确定保存</el-button>
            </div>
        </el-dialog>

        <!-- 数据列表 -->
        <el-table :data="tableData" style="width: 100%;margin-top: 10px" border :row-class-name="tableRowClassName"
            stripe @selection-change="handleSelectionChange">
            <el-table-column type="selection">
            </el-table-column>
            <el-table-column prop="name" label="申请人">
            </el-table-column>
            <el-table-column prop="phone" label="电话">
            </el-table-column>
            <el-table-column prop="age" label="年龄">
            </el-table-column>
            <el-table-column prop="phone" label="电话号码">
            </el-table-column>
            <el-table-column prop="cardId" label="身份证号">
            </el-table-column>
            <el-table-column prop="address" label="地址">
            </el-table-column>
            <el-table-column prop="sex" label="性别">
                <template slot-scope="scope">
                    <el-tag type="danger" v-show="scope.row.sex == 2">女</el-tag>
                    <el-tag v-if="scope.row.sex == 1">男</el-tag>
                </template>
            </el-table-column>
            <el-table-column prop="volunteer" label="是否为志愿者">
                <template slot-scope="scope">
                        <el-tag v-if="scope.row.volunteer == 1">是</el-tag>
                        <el-tag type="danger" v-if="scope.row.volunteer == 3">不是</el-tag>
                    </template>
            </el-table-column>
            <el-table-column prop="animalImage" label="动物图片" width="100">
                <template slot-scope="scope">
                    <img :src="scope.row.animalImage" alt="" srcset="" width="90px" height="90px">
                </template>
            </el-table-column>
            <el-table-column prop="animalName" label="动物名">
            </el-table-column>
            <el-table-column prop="nickName" label="动物昵称">
            </el-table-column>
            <el-table-column prop="apply" label="申请状态">
                <template slot-scope="scope">
                    <el-tag v-if="scope.row.apply == 1">申请中</el-tag>
                    <el-tag type="success" v-if="scope.row.apply == 2">申请通过</el-tag>
                    <el-tag type="danger" v-if="scope.row.apply == 3">申请未通过</el-tag>
                </template>
            </el-table-column>
            <!-- 操作 -->
            <el-table-column label="操作" width="250">
                <template slot-scope="scope">

                    <!-- 申请通过按钮按钮 -->
                        <el-button v-if="scope.row.apply == 1" type="success" size="mini" slot="reference"
                            icon="el-icon-check" @click="pass(scope.row)">申请通过</el-button>
                    <!-- 申请不通过按钮 -->
                    <el-button v-if="scope.row.apply == 1" type="danger" size="mini" @click="notPass(scope.row)"
                        style="margin-left: 10px;" icon="el-icon-close">不通过</el-button>

                    <!-- 申请未通过和通过的tag -->
                    <el-tag v-if="scope.row.apply == 2" type="success">申请已通过</el-tag>
                    <el-tag v-if="scope.row.apply == 3" type="danger">申请未通过</el-tag>
                </template>
            </el-table-column>
        </el-table>

        <!-- 分页 -->
        <el-row>
            <el-col style="text-align:left;margin-top: 10px;">
                <el-pagination @current-change="handleCurrentChange" :current-page="currentpage" :page-size="pagesize"
                    layout="total, prev, pager, next" :total="total">
                </el-pagination>
            </el-col>
        </el-row>

    </div>
</template>

<script>
import { getAllAdopt, getAdoptByApply, updateAdoptApply } from '@/api/AdoptAPI.js';
import htmlToExcel from '@/utils/htmlToExcel.js'
export default {
    name: 'User',

    data() {
        return {
            //表格中选中的数据
            selectData: [],
            selectWindow: false,
            options: [
                {
                    value: 1,
                    label: '申请中'
                },
                {
                    value: 2,
                    label: '申请成功'
                },
                {
                    value: 3,
                    label: '申请失败'
                }],
            tableData: [],
            apply: '',
            total: 0,  //总数据条数
            currentpage: 1,  //当前所在页默认是第一页
            pagesize: 5,  //每页显示多少行数据 默认设置为10
            addFormVisible: false,
            visible: false,
            dialogFormVisible: false,
            formLabelWidth: '120px',
            dialogVisible: false,
            dialogVisible2: false,
            updateVisible: false,
        };
    },

    mounted() {

    },

    methods: {
        //导出
        exportExcel() {
            htmlToExcel.getExcel('#selectTable', '领养申请申请信息')
        },
        //显示预览弹窗
        exportExcelSelect() {
            if (this.selectData.length < 1) {
                this.$message.error('请选择要导出的内容！');
                return false;
            }
            this.selectWindow = true;
        },
        //选中数据
        handleSelectionChange(val) {
            this.selectData = val;
        },
        tableRowClassName({ row, rowIndex }) {
            if (rowIndex === 1) {
                return 'warning-row';
            } else if (rowIndex === 3) {
                return 'success-row';
            }
            return '';
        },
        async handleCurrentChange(currentPage) {
            let { data: res } = await getAllAdopt(currentPage, 5)
            this.tableData = res.result.records
            this.total = res.result.total
        },
        async notPass(row) {
            let { data: res } = await updateAdoptApply(row.adoptId, 3)
            if (res.success) {
                this.$message.success("申请未通过!")
                this.tableData = res.result.records
                this.total = res.result.total
            } else {
                this.$message.error(res.msg)
            }
        },
        async pass(row) {
            let { data: res } = await updateAdoptApply(row.adoptId, 2)
            if (res.success) {
                this.$message.success("申请已通过!")
                this.tableData = res.result.records
                this.total = res.result.total
                this.visible = false
            } else {
                this.$message.error(res.msg)
            }
        },
        async search() {
            if (!this.apply) {
                let { data: res } = await getAllAdopt(1, 5)
                this.tableData = res.result.records
                this.total = res.result.total
            } else {
                let { data: res } = await getAdoptByApply(this.apply)
                if (res.success) {
                    this.tableData = res.result
                    this.total = res.result.length
                    this.$message.success("搜索成功!")
                } else {
                    this.$message.error(res.msg)
                }
            }
        },
    },
    async created() {
        let { data: res } = await getAllAdopt(1, 5)
        this.tableData = res.result.records
        this.total = res.result.total
    }
};
</script>

<style lang="less" scoped></style>