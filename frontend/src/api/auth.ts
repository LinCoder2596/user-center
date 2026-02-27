import { http } from './http'
import type { CurrentUser, MenuNode } from '../store/auth'

export interface TokenResponse {
  accessToken: string
  refreshToken: string
  expiresInSeconds: number
}

export const authApi = {
  login(username: string, password: string) {
    return http.post<any, TokenResponse>('/api/auth/login', { username, password })
  },
  refresh(refreshToken: string) {
    return http.post<any, TokenResponse>('/api/auth/refresh', { refreshToken })
  },
  logout(accessToken: string) {
    return http.post<any, void>(
      '/api/auth/logout',
      {},
      {
        headers: { Authorization: `Bearer ${accessToken}` },
      },
    )
  },
  me() {
    return http.get<any, CurrentUser>('/api/auth/me')
  },
  menus() {
    return http.get<any, MenuNode[]>('/api/auth/menus')
  },
}

