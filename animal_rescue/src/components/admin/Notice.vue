<template>
    <div>
        <el-breadcrumb separator="/" style="height: 35px;" separator-class="el-icon-arrow-right">
            <el-breadcrumb-item :to="'/adminHome'">首页</el-breadcrumb-item>
            <el-breadcrumb-item>{{ this.$route.meta.title }}</el-breadcrumb-item>
        </el-breadcrumb>

        <el-input placeholder="标题" prefix-icon="el-icon-search" v-model.trim="searchInfo.title" clearable
            style="width: 200px;"></el-input>
        <el-button type="primary" icon="el-icon-search" @click="search" style="margin-left: 10px;">搜索</el-button>
        <el-button type="primary" icon="el-icon-plus" @click="addNotice()" style="margin-left: 10px;">添加公告</el-button>
        <!-- excel导出 -->
        <el-button type="primary" style="margin-left: 20px;" @click="exportExcelSelect"
            icon="el-icon-folder-add">导出Excel文件</el-button>
        <!--预览弹窗表格-->
        <el-dialog title="表格保存预览" width="70%" :visible.sync="selectWindow">
            <el-table :data="selectData" id="selectTable" height="380px">
                <el-table-column prop="title" label="标题">
                </el-table-column>
                <el-table-column prop="content" label="内容">
                </el-table-column>
                <el-table-column prop="publishTime" label="发布时间">
                </el-table-column>
            </el-table>
            <div slot="footer" class="dialog-footer">
                <el-button type="primary" @click="exportExcel">确定保存</el-button>
            </div>
        </el-dialog>

        <el-table :data="tableData" style="width: 100%;margin-top: 10px" border :row-class-name="tableRowClassName"
            stripe @selection-change="handleSelectionChange">
            <el-table-column type="selection">
            </el-table-column>
            <el-table-column prop="image" label="公告图片" width="200">
                <template slot-scope="scope">
                    <img :src="scope.row.image" alt="" srcset="" width="90px" height="90px">
                </template>
            </el-table-column>
            <el-table-column prop="title" label="标题">
            </el-table-column>
            <el-table-column prop="content" label="内容">
            </el-table-column>
            <el-table-column prop="publishTime" label="发布时间">
            </el-table-column>
            <el-table-column label="操作" width="300">
                <template slot-scope="scope">
                    <el-button type="primary" size="mini" @click="updateOpen(scope.row)"
                        icon="el-icon-edit">修改公告信息</el-button>
                    <el-popconfirm v-model="visible" title="确定要删除此公告吗？" @confirm='handleConfirm(scope.row)'
                        @cancel='visible = false'>
                        <el-button type="danger" size="mini" slot="reference"
                            style="margin-left: 20px;">删除公告</el-button>
                    </el-popconfirm>
                </template>
            </el-table-column>
        </el-table>

        <!-- 添加公告 -->
        <el-dialog title="添加公告" :visible.sync="addFormVisible" :show-close="false">
            <el-form :model="addform">
                <el-form-item label="标题" :label-width="formLabelWidth">
                    <el-input v-model="addform.title" autocomplete="off" required maxlength="50"
                        show-word-limit></el-input>
                </el-form-item>
                <el-form-item label="内容" :label-width="formLabelWidth">
                    <el-input type="textarea" v-model="addform.content" autocomplete="off" required maxlength="300"
                        show-word-limit></el-input>
                </el-form-item>
                <el-form-item label="公告图片" :label-width="formLabelWidth">
                    <el-upload action="http://127.0.0.1:8686/upload" list-type="picture-card"
                        :on-preview="handlePictureCardPreview" :on-remove="handleRemove" :on-success="setUrl" :limit="1"
                        ref='upload1'>
                        <i class="el-icon-plus"></i>
                    </el-upload>
                    <el-dialog :visible.sync="dialogVisible">
                        <img width="100%" :src="addform.image" alt="">
                    </el-dialog>
                </el-form-item>
            </el-form>
            <div slot="footer" class="dialog-footer">
                <el-button @click="quxiao()">取 消</el-button>
                <el-button type="primary" @click="addSubmit()">确 定</el-button>
            </div>
        </el-dialog>

        <el-dialog title="修改公告信息" :visible.sync="updateVisible" :show-close="false">
            <el-form :model="form">
                <el-form-item label="标题" :label-width="formLabelWidth">
                    <el-input v-model="form.title" autocomplete="off" required maxlength="50"></el-input>
                </el-form-item>
                <el-form-item label="内容" :label-width="formLabelWidth">
                    <el-input type="textarea" v-model="form.content" autocomplete="off" required
                        maxlength="300"></el-input>
                </el-form-item>
                <el-form-item label="公告图片" :label-width="formLabelWidth">
                    <el-upload action="http://127.0.0.1:8686/upload" list-type="picture-card"
                        :on-preview="handlePictureCardPreview2" :on-remove="handleRemove2" :on-success="setUrl2"
                        :limit="1" ref='upload2'>
                        <i class="el-icon-plus"></i>
                    </el-upload>
                    <el-dialog :visible.sync="dialogVisible2">
                        <img width="100%" :src="form.image" alt="">
                    </el-dialog>
                </el-form-item>
            </el-form>
            <div slot="footer" class="dialog-footer">
                <el-button @click="quxiao()">取 消</el-button>
                <el-button type="primary" @click="updateSubmit()">确 定</el-button>
            </div>
        </el-dialog>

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
import { getAllNotice, addNotice, updateNotice, deleteNotice, searchNotice } from '@/api/NoticeAPI.js';
import htmlToExcel from '@/utils/htmlToExcel.js'
export default {
    name: 'CslVueUser',

    data() {
        return {
            //表格中选中的数据
            selectData: [],
            selectWindow: false,
            tableData: [],
            searchInfo: {
                realname: ''
            },
            total: 0,  //总数据条数
            currentpage: 1,  //当前所在页默认是第一页
            pagesize: 5,  //每页显示多少行数据 默认设置为10
            addFormVisible: false,
            visible: false,
            dialogFormVisible: false,
            formLabelWidth: '120px',
            dialogVisible: false,
            dialogVisible2: false,
            form: {
                noticeId: '',
                title: '',
                content: '',
                publishTime: '',
                image: ''
            },
            addform: {
                title: '',
                content: '',
                image: ''
            },
            updateVisible: false,
        };
    },

    mounted() {

    },
    methods: {
        quxiao() {
            this.addFormVisible = false
            this.updateVisible = false
            this.$refs.upload1.clearFiles();
            this.$refs.upload2.clearFiles();
        },
        //导出
        exportExcel() {
            htmlToExcel.getExcel('#selectTable', '社区公告信息')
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
            let { data: res } = await getAllNotice(currentPage, 5)
            this.tableData = res.result.records
            this.total = res.result.total
        },
        async updateSubmit() {
            let isEmpty = this.$infoRule(this.form)
            if (isEmpty == true) {
                this.$message.error("信息不完整!")
                return;
            }
            let { data: res } = await updateNotice(this.form)
            if (res.success) {
                this.$message.success("更新成功")
                this.updateVisible = false
                this.$refs.upload2.clearFiles();
            } else {
                this.$message.error(res.msg)
            }
        },
        updateOpen(row) {
            this.form = row
            this.updateVisible = true
        },
        async handleConfirm(row) {
            let { data: res } = await deleteNotice(row.noticeId)
            if (res.success) {
                this.$message.success("删除公告" + row.title + "成功")
                this.tableData = res.result.records
                this.total = res.result.total
                this.visible = false
            } else {
                this.$message.error(res.msg)
            }
        },
        async addSubmit() {
            let isEmpty = this.$infoRule(this.addform)
            if (isEmpty == true) {
                this.$message.error("公告信息不完整!")
                return;
            }
            let { data: res } = await addNotice(this.addform)
            if (res.success) {
                this.$message.success("添加成功!")
                this.tableData = res.result.records
                this.total = res.result.total
                this.$refs.upload1.clearFiles();
                this.addFormVisible = false
            } else {
                this.$message.error(res.msg)
            }
        },
        addNotice() {
            this.addform.title = ''
            this.addform.content = ''
            this.addFormVisible = true
        },
        async search() {
            let a = this.searchInfo
            if (a.title == '') {
                let { data: res } = await getAllNotice(1, 5)
                this.tableData = res.result.records
                this.total = res.result.total
            } else {
                let { data: res } = await searchNotice(a.title)
                if (res.success) {
                    this.tableData = res.result.records
                    this.total = res.result.total
                    this.$message.success("搜索成功!")
                } else {
                    this.$message.error(res.msg)
                }
            }
        },
        handleRemove(file, fileList) {
            this.addform.image = ''
        },
        setUrl(response, file, fileList) {
            this.addform.image = response
        },
        handlePictureCardPreview(file) {
            this.addform.image = file;
            this.dialogVisible = true;
        },
        handleRemove2(file, fileList) {
            this.form.image = ''
        },
        setUrl2(response, file, fileList) {
            this.form.image = response
        },
        handlePictureCardPreview2(file) {
            this.form.image = file;
            this.dialogVisible2 = true;
        }
    },
    async created() {
        let { data: res } = await getAllNotice(1, 5)
        this.tableData = res.result.records
        this.total = res.result.total
    }
};
</script>