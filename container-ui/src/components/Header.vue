<script setup>
import { ArrowDownBold } from "@element-plus/icons-vue";
import { Expand } from "@element-plus/icons-vue";
import router from "@/router/index.js";
import { ElMessageBox } from "element-plus";

const user_data = JSON.parse(sessionStorage.getItem('user'));

function toUser() {
  router.push('/Home');
}

async function toLogin() {
  try {
    await ElMessageBox.confirm('确定要退出登录吗?', '提示', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    });
    router.push('/');
    sessionStorage.clear();
  } catch (error) {
    // 用户点击了取消，不做任何操作
  }
}
</script>

<template>
  <div style="display: flex;">
    <div style="margin-right: 0; margin-top: 20px; font-size: 20px">
      <el-icon>
        <Expand/>
      </el-icon>
    </div>

    <div style="font-size: 45px; flex: 1; text-align: center">
      <span>欢迎来到仓库管理系统</span>
    </div>

    <div style="margin-right: auto; display: flex; align-items: center;">
      <span>{{ user_data?.user?.name }}</span>
      <el-dropdown>
        <el-icon style="margin-left: 3px; margin-top: 1px; font-size: 30px">
          <ArrowDownBold/>
        </el-icon>
        <template #dropdown>
          <el-dropdown-menu>
            <el-dropdown-item @click="toUser">个人中心</el-dropdown-item>
            <el-dropdown-item @click="toLogin">退出登录</el-dropdown-item>
          </el-dropdown-menu>
        </template>
      </el-dropdown>
    </div>
  </div>
</template>

<style scoped>
</style>
