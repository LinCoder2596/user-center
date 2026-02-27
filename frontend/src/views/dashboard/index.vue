<script setup lang="ts">
import { useAuthStore } from '../../store/auth'

const auth = useAuthStore()
</script>

<template>
  <el-card>
    <div style="font-size: 16px; font-weight: 600">Dashboard</div>
    <div style="margin-top: 12px">当前用户：{{ auth.user?.username }}</div>
    <div style="margin-top: 6px">超级管理员：{{ auth.user?.superAdmin }}</div>
  </el-card>
</template>

