<script setup lang="ts">
import { onMounted, ref } from 'vue'
import { systemApi, type DepartmentTreeNode } from '../../../api/system'

const loading = ref(false)
const tree = ref<DepartmentTreeNode[]>([])

async function load() {
  loading.value = true
  try {
    tree.value = await systemApi.deptTree()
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
    <el-tree
      v-loading="loading"
      :data="tree"
      node-key="id"
      :props="{ label: 'name', children: 'children' }"
      default-expand-all
    />
  </el-card>
</template>

<style scoped lang="scss">
.toolbar {
  margin-bottom: 12px;
}
</style>

