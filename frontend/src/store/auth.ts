import { defineStore } from 'pinia'
import { authApi } from '../api/auth'

export interface CurrentUser {
  id: number
  username: string
  nickname?: string | null
  departmentId?: number | null
  superAdmin: boolean
  roles: string[]
  permissions: string[]
}

export interface MenuNode {
  id: number
  parentId: number
  name: string
  path?: string
  component?: string
  icon?: string
  sort?: number
  hidden?: number
  type?: string
  permissionCode?: string
  children?: MenuNode[]
}

export const useAuthStore = defineStore('auth', {
  state: () => ({
    accessToken: localStorage.getItem('accessToken') || '',
    refreshToken: localStorage.getItem('refreshToken') || '',
    user: null as CurrentUser | null,
    menus: [] as MenuNode[],
  }),
  actions: {
    setTokens(accessToken: string, refreshToken: string) {
      this.accessToken = accessToken
      this.refreshToken = refreshToken
      localStorage.setItem('accessToken', accessToken)
      localStorage.setItem('refreshToken', refreshToken)
    },
    clear() {
      this.accessToken = ''
      this.refreshToken = ''
      this.user = null
      this.menus = []
      localStorage.removeItem('accessToken')
      localStorage.removeItem('refreshToken')
    },
    async login(username: string, password: string) {
      const token = await authApi.login(username, password)
      this.setTokens(token.accessToken, token.refreshToken)
      await this.ensureLoaded(true)
    },
    async ensureLoaded(force = false) {
      if (!this.accessToken) return
      if (!force && this.user && this.menus.length) return
      this.user = await authApi.me()
      this.menus = await authApi.menus()
    },
    async logout() {
      try {
        if (this.accessToken) {
          await authApi.logout(this.accessToken)
        }
      } finally {
        this.clear()
      }
    },
  },
})

