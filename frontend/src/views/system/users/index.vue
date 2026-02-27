<script setup lang="ts">
import { onMounted, reactive, ref } from 'vue'
import { systemApi, type UserVO } from '../../../api/system'

const loading = ref(false)
const query = reactive({
  keyword: '',
  pageNo: 1,
  pageSize: 10,
})
const total = ref(0)
const records = ref<UserVO[]>([])

async function load() {
  loading.value = true
  try {
    const page = await systemApi.pageUsers(query.pageNo, query.pageSize, query.keyword || undefined)
    records.value = page.records
    total.value = page.total
  } finally {
    loading.value = false
  }
}

onMounted(load)
</script>

<template>
  <el-card>
    <div class="toolbar">
      <el-input v-model="query.keyword" placeholder="搜索用户名/昵称/手机号" style="width: 240px" clearable @keyup.enter="load" />
      <el-button type="primary" @click="load">查询</el-button>
    </div>

    <el-table :data="records" :loading="loading" style="width: 100%">
      <el-table-column prop="id" label="ID" width="90" />
      <el-table-column prop="username" label="用户名" />
      <el-table-column prop="nickname" label="昵称" />
      <el-table-column prop="phone" label="手机号" />
      <el-table-column prop="status" label="状态" width="90" />
      <el-table-column prop="departmentId" label="部门ID" width="110" />
    </el-table>

    <div class="pager">
      <el-pagination
        v-model:current-page="query.pageNo"
        v-model:page-size="query.pageSize"
        layout="total, prev, pager, next, sizes"
        :total="total"
        @change="load"
      />
    </div>
  </el-card>
</template>

<style scoped lang="scss">
.toolbar {
  display: flex;
  gap: 12px;
  margin-bottom: 12px;
}

.pager {
  margin-top: 12px;
  display: flex;
  justify-content: flex-end;
}
</style>

