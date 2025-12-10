<script setup>

import {HomeFilled,Pointer,Present} from "@element-plus/icons-vue";
import { ref } from 'vue';
const menu = ref([
  {
    menuClick: '/Admin',
    menuName: '管理员管理',
    menuIcon: Pointer
  },
  {
    menuClick: '/User',
    menuName: '用户',
    menuIcon: Present
  }
]);
</script>

<template>

  <el-menu style="height:100vh" default-active="/Home" router>
    <el-menu-item index="/Home">
      <el-icon><HomeFilled /></el-icon>
      <span>首页</span>
    </el-menu-item>
    <el-menu-item
        v-for="(item,i) in menu"
        :key="i"
        :index="item.menuClick"
        >
      <el-icon><component :is="item.menuIcon" /></el-icon>
      <span>{{ item.menuName }}</span>
     </el-menu-item>

  </el-menu>

</template>

<style scoped>

</style>