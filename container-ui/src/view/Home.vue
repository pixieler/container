<template>
  <div>
    <el-descriptions title="用户信息">
      <el-descriptions-item label="用户名">{{ user.name }}</el-descriptions-item>
      <el-descriptions-item label="账号">{{ user.no }}</el-descriptions-item>
    </el-descriptions>

    <el-form @submit.prevent="updateUser"style="width: 200px">
      <el-form-item label="新用户名">
        <el-input v-model="newName" placeholder="请输入新的用户名"></el-input>
      </el-form-item>
      <el-form-item label="新密码">
        <el-input type="password" v-model="newPassword" placeholder="请输入新的密码"></el-input>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" native-type="submit">更新信息</el-button>
      </el-form-item>
    </el-form>
  </div>
</template>

<script setup>
import { ref } from 'vue';
import axios from 'axios';
import { ElMessage } from 'element-plus';

const user = JSON.parse(sessionStorage.getItem('user')).user;
const newName = ref('');
const newPassword = ref('');

const updateUser = async () => {
  try {
    const res = await axios.post('/user/update', {
      id:user.id,
      no: user.no,
      name: newName.value,
      password: newPassword.value
    });
    if (res.data.code === 200) {
      ElMessage.success('更新成功');
      user.name = newName.value;
      sessionStorage.setItem('user', JSON.stringify({ user, timestamp: new Date().getTime() }));
    } else {
      ElMessage.error('更新失败');
    }
  } catch (error) {
    console.error(error);
  }
};
</script>