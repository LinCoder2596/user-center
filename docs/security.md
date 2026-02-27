# 权限与 JWT 流程

## 认证（AuthN）

### 登录

1. 客户端调用 `POST /api/auth/login` 提交用户名密码
2. 后端通过 Spring Security 认证（UserDetailsService + PasswordEncoder）
3. 登录成功后签发：
   - Access Token：JWT（含 jti、userId、username、roles、perms 等 claims）
   - Refresh Token：随机串（存储在 Redis）
4. Redis 登录态：
   - Access Token 的 jti 会写入 Redis 并设置过期时间，用于登出/吊销
   - Refresh Token -> userId 的映射写入 Redis，用于刷新令牌

### 请求鉴权

1. 客户端在请求头携带：`Authorization: Bearer <accessToken>`
2. `JwtAuthenticationFilter` 解析 JWT 并校验签名与 issuer
3. 校验通过后读取 jti，并检查 Redis 中是否存在（不存在视为已登出/失效）
4. 将用户信息与权限写入 SecurityContext，用于后续鉴权

### 刷新令牌

1. 客户端调用 `POST /api/auth/refresh` 提交 refreshToken
2. 后端在 Redis 校验 refreshToken 并拿到 userId
3. 重新签发新的 accessToken + refreshToken（旧 refreshToken 会被删除）

## 授权（AuthZ）

### 权限模型

- 用户与角色：`sys_user_role_link`
- 角色与权限：`sys_role_permission_link`
- 角色与菜单：`sys_role_menu_link`
- 权限编码以字符串表示，例如：`system:user:list`

### 访问控制

- 接口使用 `@PreAuthorize("@perm.has('xxx:yyy:zzz')")` 进行权限校验
- `PermissionChecker` 从当前 Authentication 的 authorities 中判断是否包含指定 permissionCode
- 超级管理员（superAdmin=1）直接放行

### 菜单与动态路由

- 后端 `GET /api/auth/menus` 返回当前用户可见菜单树
- 前端根据 `component` 字段映射到 `src/views/**` 下的页面并动态注册路由

