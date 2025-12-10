<template>
  <el-container style="height: 100vh;">
    <el-header></el-header>
    <el-main>
      <el-row type="flex" class="row-bg" justify="center" align="middle">
        <el-col :span="8">
          <el-card class="box-card">
            <div slot="header" class="clearfix">
              <span>{{ showLoginForm ? '登录' : '注册' }}</span>
            </div>
            <el-form @submit.prevent="submitForm">
              <el-form-item label="账号">
                <el-input v-model="no" required></el-input>
              </el-form-item>
              <el-form-item label="密码">
                <el-input type="password" v-model="password" required></el-input>
              </el-form-item>
              <el-form-item >
                <el-button type="primary" native-type="submit">{{ showLoginForm ? '登录' : '注册' }}</el-button>
              </el-form-item>
            </el-form>
            <el-button type="text" @click="showLoginForm = !showLoginForm">{{ showLoginForm ? '前往注册' : '前往登录' }}</el-button>
          </el-card>
        </el-col>
      </el-row>
    </el-main>
    <el-footer></el-footer>
  </el-container>
</template>

<script setup>
import { ref } from 'vue';
import {useStore} from "vuex";
import axios from 'axios';
import { ElMessage } from 'element-plus';
import router from "@/router/index.js";

const showLoginForm = ref(true);
const no = ref('');
const password = ref('');
const store = useStore();
const submitForm = async () => {
  if (showLoginForm.value) {
    // 这里可以添加登录逻辑，例如发送请求到后端验证用户
    try {
      const res = await axios.post('/user/login', {
        no: no.value,
        password: password.value
      });
      if (res.data.code === 200) {
        sessionStorage.setItem("CurUser", JSON.stringify(res.data.data));
        console.log(res.data.data);
        store.commit('setMenu', res.data.data.menu);
        ElMessage.success('登录成功');
        const data = {
          user: res.data.data,
          timestamp: new Date().getTime() // 存储当前的时间戳
        };
        sessionStorage.setItem('user', JSON.stringify(data)); // 存储用户数据到sessionStorage

        await router.push('/Home');
        console.log(res.data);
    }
    else{
      ElMessage.error('登录失败，用户名或密码错误');
      }} catch (error) {
      console.error(error);
    }

  } else {
    try {
      const res = await axios.post('/user/register', {
        no: no.value,
        password: password.value
      });
      if(res.data.code === 200) {
        ElMessage.success('注册成功');
      }
      else{
        ElMessage.error('注册失败，用户名被占用');
      }
      console.log(res.data);
    } catch (error) {
      console.error(error);

    }
  }
};
// 在页面加载时检查用户是否已经登录
const data = JSON.parse(localStorage.getItem('user'));
if (data) {
  const now = new Date().getTime();
  const oneDay = 24 * 60 * 60 * 1000; // 24小时
  if (now - data.timestamp > oneDay) {
    // 如果超过了有效期，清除数据
    localStorage.removeItem('user');
    router.push('/'); // 如果用户未登录，重定向到登录页面
  }
} else {
  router.push('/'); // 如果用户未登录，重定向到登录页面
}
</script>

<style scoped>
.el-header,
.el-footer {
  background-color: #b3c0d1;
  color: #333;
  text-align: center;
  line-height: 60px;
}

.el-main {
  background-color: #e9eef3;
  color: #333;
  text-align: center;
  line-height: 160px;
}

.box-card {
  margin-top: 30px;
}
</style>