import type { RouteRecordRaw } from 'vue-router'
import type { MenuNode } from '../store/auth'

const viewModules = import.meta.glob('../views/**/*.vue')

function normalizeChildPath(path: string) {
  return path.startsWith('/') ? path.slice(1) : path
}

function resolveView(component?: string) {
  if (!component) return undefined
  const key = `../views/${component}.vue`
  const loader = viewModules[key]
  if (loader) return loader as any
  return undefined
}

export function buildRoutesFromMenus(menus: MenuNode[]): RouteRecordRaw[] {
  const results: RouteRecordRaw[] = []
  const walk = (nodes: MenuNode[]) => {
    for (const n of nodes) {
      if (n.children?.length) {
        walk(n.children)
        continue
      }
      if (!n.path) continue
      const component = resolveView(n.component)
      if (!component) continue
      results.push({
        path: normalizeChildPath(n.path),
        name: `menu_${n.id}`,
        component,
        meta: { title: n.name, icon: n.icon, permissionCode: n.permissionCode, menuId: n.id },
      })
    }
  }
  walk(menus)
  return results
}
