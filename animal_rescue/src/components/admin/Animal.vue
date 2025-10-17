<template>
    <div>
        <!-- 面包屑 -->
        <el-breadcrumb separator="/" style="height: 35px;" separator-class="el-icon-arrow-right">
            <el-breadcrumb-item :to="'/home'">首页</el-breadcrumb-item>
            <el-breadcrumb-item>{{ this.$route.meta.title }}</el-breadcrumb-item>
        </el-breadcrumb>

        <!-- 搜索内容 -->
        <el-input placeholder="动物名" prefix-icon="el-icon-search" v-model.trim="name" clearable
            style="width: 200px;"></el-input>
        <el-button type="primary" icon="el-icon-search" @click="search" style="margin-left: 10px;">搜索</el-button>

        <el-button type="primary" icon="el-icon-plus" @click="addNotice()" style="margin-left: 10px;">添加动物</el-button>

        <!-- excel导出 -->
        <el-button type="primary" style="margin-left: 20px;" @click="exportExcelSelect"
            icon="el-icon-folder-add">导出Excel文件</el-button>
        <!--excel导出预览弹窗表格-->
        <el-dialog title="表格保存预览" width="70%" :visible.sync="selectWindow">
            <el-table :data="selectData" id="selectTable" height="380px">
                <el-table-column prop="animalName" label="姓名">
                </el-table-column>
                <el-table-column prop="nickName" label="昵称">
                </el-table-column>
                <el-table-column prop="weight" label="体重">
                </el-table-column>
                <el-table-column prop="age" label="年龄">
                </el-table-column>
                <el-table-column prop="sex" label="性别">
                    <template slot-scope="scope">
                        <el-tag type="danger" v-if="scope.row.sex == 2">母</el-tag>
                        <el-tag v-if="scope.row.sex == 1">公</el-tag>
                    </template>
                </el-table-column>
                <el-table-column prop="vaccine" label="疫苗注射">
                    <template slot-scope="scope">
                        <el-tag type="success" v-if="scope.row.vaccine == 1">已注射</el-tag>
                        <el-tag type="danger" v-if="scope.row.vaccine == 2">未注射</el-tag>
                    </template>
                </el-table-column>
                <el-table-column prop="adopt" label="是否被领养">
                    <template slot-scope="scope">
                        <el-tag v-if="scope.row.adopt == 1">未领养</el-tag>
                        <el-tag v-if="scope.row.adopt == 2">已领养</el-tag>
                    </template>
                </el-table-column>
                <el-table-column prop="userInfo" label="领养人信息">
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
            <el-table-column prop="animalImage" label="动物图片" width="200">
                <template slot-scope="scope">
                    <img :src="scope.row.animalImage" alt="" srcset="" width="90px" height="90px">
                </template>
            </el-table-column>
            <el-table-column prop="animalName" label="动物名">
            </el-table-column>
            <el-table-column prop="nickName" label="昵称">
            </el-table-column>
            <el-table-column prop="weight" label="体重">
            </el-table-column>
            <el-table-column prop="age" label="年龄">
            </el-table-column>
            <el-table-column prop="vaccine" label="是否注射疫苗">
                <template slot-scope="scope">
                    <el-tag type="success" v-if="scope.row.vaccine == 1">已注射</el-tag>
                    <el-tag type="danger" v-if="scope.row.vaccine == 2">未注射</el-tag>
                </template>
            </el-table-column>
            <el-table-column prop="sex" label="性别">
                <template slot-scope="scope">
                    <el-tag type="danger" v-show="scope.row.sex == 2">母</el-tag>
                    <el-tag v-if="scope.row.sex == 1">公</el-tag>
                </template>
            </el-table-column>
            <el-table-column prop="adopt" label="是否被领养">
                <template slot-scope="scope">
                    <el-tag type="success" v-if="scope.row.adopt == 2">已领养</el-tag>
                    <el-tag type="danger" v-if="scope.row.adopt == 1">未领养</el-tag>
                </template>
            </el-table-column>
            <el-table-column prop="userInfo" label="领养人信息">
            </el-table-column>
            <!-- 操作 -->
            <el-table-column label="操作" width="360">
                <template slot-scope="scope">
                    <!-- 修改信息按钮 -->
                    <el-button type="primary" size="mini" @click="updateOpen(scope.row)"
                        icon="el-icon-edit">修改动物信息</el-button>

                    <!-- 删除信息按钮 -->
                    <el-popconfirm v-model="visible" title="确定要删除此动物吗？" @confirm='handleConfirm(scope.row)'
                        @cancel='visible = false'>
                        <el-button type="danger" size="mini" slot="reference" style="margin-left: 10px;"
                            icon="el-icon-delete-solid">删除动物</el-button>
                    </el-popconfirm>

                </template>
            </el-table-column>
        </el-table>

        <!-- 添加弹窗 -->
        <el-dialog title="添加动物" :visible.sync="addFormVisible" :show-close="false">
            <el-form :model="addform">
                <el-form-item label="动物名称" :label-width="formLabelWidth">
                    <el-input v-model="addform.animalName" autocomplete="off" required maxlength="15"></el-input>
                </el-form-item>
                <el-form-item label="动物昵称" :label-width="formLabelWidth">
                    <el-input v-model="addform.nickName" autocomplete="off" required maxlength="15"></el-input>
                </el-form-item>
                <el-form-item label="动物体重" :label-width="formLabelWidth">
                    <el-input v-model="addform.weight" autocomplete="off" required maxlength="15"></el-input>
                </el-form-item>
                <el-form-item label="是否注射疫苗" :label-width="formLabelWidth">
                    <el-select v-model="addform.vaccine" placeholder="请选择" required>
                        <el-option v-for="item in vaccineOption" :key="item.value" :label="item.label"
                            :value="item.value">
                        </el-option>
                    </el-select>
                </el-form-item>
                <el-form-item label="性别" :label-width="formLabelWidth">
                    <el-select v-model="addform.sex" placeholder="请选择性别" required>
                        <el-option v-for="item in sexOption" :key="item.value" :label="item.label" :value="item.value">
                        </el-option>
                    </el-select>
                </el-form-item>
                <el-form-item label="年龄" :label-width="formLabelWidth">
                    <el-input v-model="addform.age" autocomplete="off" type="number" required maxlength="2"></el-input>
                </el-form-item>
                <el-form-item label="动物图片" :label-width="formLabelWidth">
                    <el-upload action="http://127.0.0.1:8686/upload" list-type="picture-card"
                        :on-preview="handlePictureCardPreview" :on-remove="handleRemove" :on-success="setUrl" :limit="1"
                        ref='upload1'>
                        <i class="el-icon-plus"></i>
                    </el-upload>
                    <el-dialog :visible.sync="dialogVisible">
                        <img width="100%" :src="addform.animalImage" alt="">
                    </el-dialog>
                </el-form-item>
            </el-form>
            <div slot="footer" class="dialog-footer">
                <el-button @click="quxiao()">取 消</el-button>
                <el-button type="primary" @click="addSubmit()">确 定</el-button>
            </div>
        </el-dialog>

        <!-- 修改弹窗 -->
        <el-dialog title="修改动物信息" :visible.sync="updateVisible" :show-close="false">
            <el-form :model="form">
                <el-form-item label="动物名称" :label-width="formLabelWidth">
                    <el-input v-model="form.animalName" autocomplete="off" required maxlength="15"></el-input>
                </el-form-item>
                <el-form-item label="动物昵称" :label-width="formLabelWidth">
                    <el-input v-model="form.nickName" autocomplete="off" required maxlength="15"></el-input>
                </el-form-item>
                <el-form-item label="动物体重" :label-width="formLabelWidth">
                    <el-input v-model="form.weight" autocomplete="off" required maxlength="15"></el-input>
                </el-form-item>
                <el-form-item label="是否注射疫苗" :label-width="formLabelWidth">
                    <el-select v-model="form.vaccine" placeholder="请选择性别" required>
                        <el-option v-for="item in vaccineOption" :key="item.value" :label="item.label"
                            :value="item.value">
                        </el-option>
                    </el-select>
                </el-form-item>
                <el-form-item label="性别" :label-width="formLabelWidth">
                    <el-select v-model="form.sex" placeholder="请选择性别" required>
                        <el-option v-for="item in sexOption" :key="item.value" :label="item.label" :value="item.value">
                        </el-option>
                    </el-select>
                </el-form-item>
                <el-form-item label="年龄" :label-width="formLabelWidth">
                    <el-input v-model="form.age" autocomplete="off" type="number" required maxlength="2"></el-input>
                </el-form-item>
                <el-form-item label="动物图片" :label-width="formLabelWidth">
                    <el-upload action="http://127.0.0.1:8686/upload" list-type="picture-card"
                        :on-preview="handlePictureCardPreview2" :on-remove="handleRemove2" :on-success="setUrl2"
                        :limit="1" ref='upload2'>
                        <i class="el-icon-plus"></i>
                    </el-upload>
                    <el-dialog :visible.sync="dialogVisible2">
                        <img width="100%" :src="form.animalImage" alt="">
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
import { addAnimal } from '@/api/AnimalAPI.js';
import { updateAnimal } from '@/api/AnimalAPI.js';
import { searchAnimal } from '@/api/AnimalAPI.js';
import { deleteAnimal } from '@/api/AnimalAPI.js';
import { getAllAnimal } from '@/api/AnimalAPI.js';
import htmlToExcel from '@/utils/htmlToExcel.js'
export default {
    name: 'User',

    data() {
        return {
            //表格中选中的数据
            selectData: [],
            selectWindow: false,
            sexOption: [
                {
                    value: 1,
                    label: '公'
                },
                {
                    value: 2,
                    label: '母'
                }],
            vaccineOption: [{
                value: 1,
                label: '已注射'
            },
            {
                value: 2,
                label: '未注射'
            }],
            tableData: [],
            name: '',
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
                animalId: '',
                animalName: '',
                nickName: '',
                weight: '',
                vaccine: '',
                sex: '',
                age: '',
                animalImage: '',
                adopt: '',
                userId: ''
            },
            addform: {
                animalName: '',
                nickName: '',
                weight: '',
                vaccine: '',
                sex: '',
                age: '',
                animalImage: '',
                adopt:1,
                userId: ''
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
            htmlToExcel.getExcel('#selectTable', '动物信息')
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
            let { data: res } = await getAllAnimal(currentPage, 5)
            this.tableData = res.result.records
            this.total = res.result.total
        },
        async updateSubmit() {
            let a = this.form
            if (!a.animalName || !a.nickName || !a.weight || !a.vaccine || !a.sex || !a.age || !a.animalImage) {
                this.$message.error("信息不完整!")
                return
            }
            let { data: res } = await updateAnimal(this.form)
            if (res.success) {
                this.$refs.upload2.clearFiles();
                this.$message.success("更新成功")
                this.updateVisible = false
            } else {
                this.$message.error(res.msg)
            }
        },
        updateOpen(row) {
            this.form = row
            this.updateVisible = true
        },
        async handleConfirm(row) {
            let { data: res } = await deleteAnimal(row.animalId)
            if (res.success) {
                this.$message.success("删除" + row.nicakName + "成功")
                this.tableData = res.result.records
                this.total = res.result.total
                this.visible = false
            } else {
                this.$message.error(res.msg)
            }
        },
        async addSubmit() {
            let a = this.addform
            console.log(a);
            
            if (!a.animalName || !a.nickName || !a.weight || !a.vaccine || !a.sex || !a.age || !a.animalImage) {
                this.$message.error("信息不完整!")
                return
            }
            let { data: res } = await addAnimal(this.addform)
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
            this.addform.animalName = ''
            this.addform.nickName = ''
            this.addform.weight = ''
            this.addform.vaccine = ''
            this.addform.sex = ''
            this.addform.age = ''
            this.addform.animalImage = ''
            this.addform.adopt = 1
            this.addform.userId = ''
            this.addFormVisible = true
        },
        async search() {
            if (!this.name) {
                let { data: res } = await getAllAnimal(1, 5)
                this.tableData = res.result.records
                this.total = res.result.total
            } else {
                let { data: res } = await searchAnimal(this.name)
                if (res.success) {
                    this.tableData = res.result
                    this.total = res.result.length
                    this.$message.success("搜索成功!")
                } else {
                    this.$message.error(res.msg)
                }
            }
        },
        handleRemove(file, fileList) {
            this.addform.animalImage = ''
        },
        setUrl(response, file, fileList) {
            this.addform.animalImage = response
        },
        handlePictureCardPreview(file) {
            this.addform.animalImage = file;
            this.dialogVisible = true;
        },
        handleRemove2(file, fileList) {
            this.form.animalImage = ''
        },
        setUrl2(response, file, fileList) {
            this.form.animalImage = response
        },
        handlePictureCardPreview2(file) {
            this.form.animalImage = file;
            this.dialogVisible2 = true;
        }
    },
    async created() {
        let { data: res } = await getAllAnimal(1, 5)
        this.tableData = res.result.records
        this.total = res.result.total
    }
};
</script>

<style lang="less" scoped></style>