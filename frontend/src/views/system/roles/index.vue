<script setup lang="ts">
import { onMounted, ref } from 'vue'
import { systemApi, type RoleVO } from '../../../api/system'

const loading = ref(false)
const roles = ref<RoleVO[]>([])

async function load() {
  loading.value = true
  try {
    roles.value = await systemApi.listRoles()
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
    <el-table :data="roles" :loading="loading" style="width: 100%">
      <el-table-column prop="id" label="ID" width="90" />
      <el-table-column prop="name" label="角色名" />
      <el-table-column prop="code" label="编码" />
    </el-table>
  </el-card>
</template>

<style scoped lang="scss">
.toolbar {
  margin-bottom: 12px;
}
</style>

