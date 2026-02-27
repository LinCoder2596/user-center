<script setup lang="ts">
import { onMounted, ref } from 'vue'
import { systemApi, type MenuNodeVO } from '../../../api/system'

const loading = ref(false)
const tree = ref<MenuNodeVO[]>([])

async function load() {
  loading.value = true
  try {
    tree.value = await systemApi.menuTree()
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
    >
      <template #default="{ data }">
        <span class="node">
          <span>{{ data.name }}</span>
          <span class="meta">{{ data.path }}</span>
        </span>
      </template>
    </el-tree>
  </el-card>
</template>

<style scoped lang="scss">
.toolbar {
  margin-bottom: 12px;
}

.node {
  display: flex;
  gap: 12px;
  align-items: center;
}

.meta {
  color: #909399;
  font-size: 12px;
}
</style>

