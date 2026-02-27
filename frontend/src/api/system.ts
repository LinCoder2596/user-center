import { http } from './http'

export interface PageResult<T> {
  pageNo: number
  pageSize: number
  total: number
  records: T[]
}

export interface UserVO {
  id: number
  username: string
  nickname?: string
  email?: string
  phone?: string
  status?: number
  departmentId?: number
  superAdmin?: number
  createTime?: string
  updateTime?: string
}

export interface RoleVO {
  id: number
  name: string
  code: string
}

export interface PermissionVO {
  id: number
  name: string
  code: string
  type?: string
}

export interface DepartmentTreeNode {
  id: number
  name: string
  parentId: number
  leader?: number
  children: DepartmentTreeNode[]
}

export interface MenuNodeVO {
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
  children: MenuNodeVO[]
}

export const systemApi = {
  pageUsers(pageNo: number, pageSize: number, keyword?: string) {
    return http.get<any, PageResult<UserVO>>('/api/users', { params: { pageNo, pageSize, keyword } })
  },
  listRoles() {
    return http.get<any, RoleVO[]>('/api/roles')
  },
  listPermissions() {
    return http.get<any, PermissionVO[]>('/api/permissions')
  },
  deptTree() {
    return http.get<any, DepartmentTreeNode[]>('/api/departments/tree')
  },
  menuTree() {
    return http.get<any, MenuNodeVO[]>('/api/menus/tree')
  },
}

