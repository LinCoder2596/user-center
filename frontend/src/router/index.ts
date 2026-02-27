import { createRouter, createWebHistory, type RouteRecordRaw } from 'vue-router'
import { useAuthStore } from '../store/auth'
import { buildRoutesFromMenus } from './menuRoutes'

const LoginView = () => import('../views/login/index.vue')
const AdminLayout = () => import('../layouts/AdminLayout.vue')
const DashboardView = () => import('../views/dashboard/index.vue')

const routes: RouteRecordRaw[] = [
  { path: '/login', name: 'login', component: LoginView, meta: { public: true } },
  {
    path: '/',
    name: 'root',
    component: AdminLayout,
    children: [{ path: '', name: 'dashboard', component: DashboardView }],
  },
]

export const router = createRouter({
  history: createWebHistory(),
  routes,
})

let routesReady = false

router.beforeEach(async (to) => {
  const auth = useAuthStore()
  const isPublic = Boolean(to.meta.public)

  if (!auth.accessToken && !isPublic) {
    return { path: '/login', query: { redirect: to.fullPath } }
  }
  if (auth.accessToken && to.path === '/login') {
    return { path: '/' }
  }

  if (auth.accessToken && !routesReady) {
    await auth.ensureLoaded()
    const dynamicRoutes = buildRoutesFromMenus(auth.menus)
    dynamicRoutes.forEach((r) => router.addRoute('root', r))
    routesReady = true
    return to.fullPath
  }

  return true
})
