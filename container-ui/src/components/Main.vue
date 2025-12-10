<script setup>
import {onMounted, reactive, ref} from 'vue';
import axios from "axios";
import { Search } from '@element-plus/icons-vue';
import { ElMessage } from 'element-plus'
//实现分页查询
const tableData = ref([]);
const total = ref(0);
const pageNum = ref(1);
const pageSize = ref(10);
const input=ref('')
const centerDialogVisible = ref(false);
const centerDialogVisible2 = ref(false);
const del = async (id) => {
  const response = await axios.get('/user/delete',{
    params:{
      id:id
  }});
  if (response.data.code === 200) {
    successMsg("删除成功")
    fetchData();
  } else {
    errorMsg('删除失败');
  }
};
const successMsg = (msg) => {
  ElMessage({
    message: msg,
    type:"success",
  })
}
const openEditDialog = (row) => {
  form.id = row.id;
  form.name = row.name;
  form.no = row.no;
  form.password = row.password;
  form.age = row.age;
  form.phone = row.phone;
  form.roleId = row.roleId;
  form.sex = row.sex+'';
  centerDialogVisible2.value = true;
};
const mod = async () => {
  const response = await axios.post('/user/update', form);
  if (response.data.code === 200) {
    successMsg("修改成功")
    centerDialogVisible2.value = false;
    fetchData();
    resetForm();
  } else {
    errorMsg('修改失败');
  }
};
const errorMsg = (msg) => {
  ElMessage({
    message: msg,
    type:"error",
  })
}
const form=reactive({
  id:0,
  name:"",
  no:'',
  password:'',
  age:'',
  phone:'',
  roleId:0,
  sex:''
});
const resetForm = () => {
  form.name = '';
  form.no = '';
  form.password = '';
  form.age = '';
  form.phone = '';
  form.sex = '1';
}
const save = async () => {
    if (form.password == ''||form.no=='') {
      errorMsg("密码和账号不能为空")
    }
    else{

      const response = await axios.post('/user/save', form);
      if (response.data.code == 200) {
        successMsg("插入成功")
        centerDialogVisible.value = false;
        fetchData();
        resetForm();
      }
      else{
        errorMsg("插入失败")

      }

    }





};

const fetchData = async (page = pageNum.value, size =pageSize.value) => {
  const response= await axios.post('/user/listPage',{
     pageSize:size,
     pageNum:page
  });
  if (response.data.code === 200) {
    const pager = response.data;
    tableData.value = pager.data;
    total.value = pager.total;
  } else {
    errorMsg('获取数据失败');
  }
};
onMounted(()=>{
  fetchData(pageNum.value,pageSize.value)
});
// 页码变化处理函数
const handleCurrentChange = (currentPage) => {
  pageNum.value = currentPage;
  fetchData(currentPage, pageSize.value);
};
// 页面大小变化处理函数
const handleSizeChange = (currentPageSize) => {
  pageSize.value = currentPageSize;
  fetchData(pageNum.value, currentPageSize);
};
const findByName =async () => {
  const response=await axios.post('http://localhost:8080/user/findByName',{
    name:input.value
  });
  if (input.value === '') {
    fetchData(pageNum.value, pageSize.value);
  }
  else{
    if (response.data.code === 200) {
      const pager = response.data;
      tableData.value = pager.data;
      total.value = pager.total;
    } else {
      alert('获取数据失败');
    }

  }


};

</script>

<template>
  <div style="margin-bottom: 3px">
    <el-input style="width: 200px" v-model="input" placeholder="请输入姓名" :suffix-icon="Search"  />
    <el-button type="primary" @click="findByName">查询</el-button>
    <el-button type="warning">重置</el-button>
    <el-button type="primary" plain @click="centerDialogVisible = true">
      新增
    </el-button>
  </div>

  <el-main>
    <el-scrollbar>
      <div>
      <el-table :data="tableData"
                :header-cell-style="{background:'blue',color:'yellow'}"
      border style="width: 100%">
        <el-table-column prop="id" label="ID" width="60" />
        <el-table-column prop="no" label="账号" width="200" />
        <el-table-column prop="name" label="姓名" width="200" />
        <el-table-column prop="sex" label="性别" width="80" >
          <template v-slot="scope">
            <el-tag :type="scope.row.sex === 1 ? 'primary' : 'success'">
              {{ scope.row.sex === 1 ? '男' : '女' }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="age" label="年龄" width="80"/>
        <el-table-column prop="roleId" label="角色ID" width="120" >
          <template v-slot="scope">
            <el-tag :type="scope.row.roleId === 0 ? 'danger' : (scope.row.roleId===1?'primary':'info')">
              {{ scope.row.roleId === 0 ? '超级管理员' : (scope.row.roleId===1?'管理员':'普通员工') }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="phone" label="电话" width="200" />
        <el-table-column prop="operate" label="操作">
          <template v-slot="scope">
          <el-button type="success" @click="openEditDialog(scope.row)">编辑</el-button>
          <el-button type="danger" @click="del(scope.row.id)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>

          <el-pagination
              v-model:current-page="pageNum"
              v-model:page-size="pageSize"
              :page-sizes="[5, 10, 20, 50]"
              layout="total,sizes, prev, pager, next,jumper"
              :total="total"
              @size-change="handleSizeChange"
              @current-change="handleCurrentChange"
          />

        <el-dialog v-model="centerDialogVisible" title="新增" width="600px">
          <el-form :model="form" label-width="auto" style="max-width: 400px">
            <el-form-item label="姓名">
              <el-input v-model="form.name" />
            </el-form-item>
            <el-form-item label="账号">
              <el-input v-model="form.no" />
            </el-form-item>
            <el-form-item label="密码">
              <el-input v-model="form.password"></el-input>
            </el-form-item>
            <el-form-item label="年龄">
              <el-input v-model="form.age"></el-input>
            </el-form-item>
            <el-form-item label=""></el-form-item>
            <el-form-item label="性别">
              <el-radio-group v-model="form.sex">
                <el-radio value='1'>男</el-radio>
                <el-radio value='2'>女</el-radio>
              </el-radio-group>
            </el-form-item>
            <el-form-item label="电话">
              <el-input v-model="form.phone"></el-input>
            </el-form-item>

          </el-form>
          
            <div class="dialog-footer">
              <el-button @click="centerDialogVisible = false">取消</el-button>
              <el-button type="primary" @click="save">
                确定
              </el-button>
            </div>
        </el-dialog>
        <el-dialog v-model="centerDialogVisible2" title="编辑" width="600px">
          <el-form :model="form" label-width="auto" style="max-width: 400px">
            <el-form-item label="姓名">
              <el-input v-model="form.name" />
            </el-form-item>
            <el-form-item label="账号">
              <el-input v-model="form.no" />
            </el-form-item>
            <el-form-item label="密码">
              <el-input v-model="form.password"></el-input>
            </el-form-item>
            <el-form-item label="年龄">
              <el-input v-model="form.age"></el-input>
            </el-form-item>
            <el-form-item label=""></el-form-item>
            <el-form-item label="性别">
              <el-radio-group v-model="form.sex">
                <el-radio value=1>男</el-radio>
                <el-radio value=2>女</el-radio>
              </el-radio-group>
            </el-form-item>
            <el-form-item label="电话">
              <el-input v-model="form.phone"></el-input>
            </el-form-item>

          </el-form>

          <div class="dialog-footer">
            <el-button @click="centerDialogVisible = false">取消</el-button>
            <el-button type="primary" @click="mod">
              确定
            </el-button>
          </div>
        </el-dialog>

    </div>
    </el-scrollbar>


  </el-main>

</template>

<style scoped>


</style>