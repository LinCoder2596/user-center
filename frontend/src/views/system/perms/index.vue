<script setup lang="ts">
import { onMounted, ref } from 'vue'
import { systemApi, type PermissionVO } from '../../../api/system'

const loading = ref(false)
const perms = ref<PermissionVO[]>([])

async function load() {
  loading.value = true
  try {
    perms.value = await systemApi.listPermissions()
  } finally {
    loading.value = false
  }
}

onMounted(load)
</script>

<template>
  <el-card>
    <div class="toolbar">
      <el-button type="primary" @click="load">刷新</el-button>
    </div>
    <el-table :data="perms" :loading="loading" style="width: 100%">
      <el-table-column prop="id" label="ID" width="90" />
      <el-table-column prop="name" label="权限名" />
      <el-table-column prop="code" label="编码" />
      <el-table-column prop="type" label="类型" width="120" />
    </el-table>
  </el-card>
</template>

<style scoped lang="scss">
.toolbar {
  margin-bottom: 12px;
}
</style>

