<script setup lang="ts">
import { computed } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { useAuthStore, type MenuNode } from '../store/auth'

const route = useRoute()
const router = useRouter()
const auth = useAuthStore()

const active = computed(() => route.path)

const visibleMenus = computed(() => (auth.menus || []).filter((m) => m.hidden !== 1))

function hasChildren(m: MenuNode) {
  return Boolean(m.children && m.children.length)
}

function logout() {
  auth.logout().finally(() => router.replace('/login'))
}
</script>

<template>
  <el-container class="layout">
    <el-aside class="aside" width="220px">
      <div class="logo" @click="router.push('/')">User Center</div>
      <el-menu :default-active="active" router class="menu" background-color="#001529" text-color="#cfd3dc" active-text-color="#ffffff">
        <el-menu-item index="/">
          <span>Dashboard</span>
        </el-menu-item>
        <template v-for="m in visibleMenus" :key="m.id">
          <el-sub-menu v-if="hasChildren(m)" :index="m.path || String(m.id)">
            <template #title>
              <span>{{ m.name }}</span>
            </template>
            <el-menu-item v-for="c in (m.children || []).filter((x) => x.hidden !== 1)" :key="c.id" :index="c.path || ''">
              <span>{{ c.name }}</span>
            </el-menu-item>
          </el-sub-menu>
          <el-menu-item v-else :index="m.path || ''">
            <span>{{ m.name }}</span>
          </el-menu-item>
        </template>
      </el-menu>
    </el-aside>
    <el-container>
      <el-header class="header">
        <div class="header-right">
          <span class="user">{{ auth.user?.username }}</span>
          <el-button type="primary" text @click="logout">退出登录</el-button>
        </div>
      </el-header>
      <el-main class="main">
        <RouterView />
      </el-main>
    </el-container>
  </el-container>
</template>

<style scoped lang="scss">
.layout {
  height: 100%;
}

.aside {
  background: #001529;
  color: #fff;
}

.logo {
  height: 56px;
  display: flex;
  align-items: center;
  padding: 0 16px;
  font-weight: 600;
  cursor: pointer;
}

.menu {
  border-right: 0;
}

.header {
  background: #fff;
  display: flex;
  align-items: center;
  justify-content: flex-end;
}

.header-right {
  display: flex;
  align-items: center;
  gap: 12px;
}

.main {
  padding: 16px;
}
</style>

