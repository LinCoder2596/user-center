# 用户中心（User Center）

企业级用户中心示例：前后端分离，支持 JWT 认证、RBAC 权限（角色/权限/菜单）、部门数据权限（部门隔离）、超级管理员、Redis 登录态校验，并预留 OAuth/CAS 扩展入口。

## 技术栈

- 后端：Spring Boot 3 + JDK 17 + Spring Security 6 + JWT + Redis + MyBatis-Plus + MapStruct
- 前端：Vue 3 + TypeScript + Vite + SCSS + Vue Router + Pinia + Axios + Element Plus
- 数据库：MySQL 8

## 快速启动（推荐：Docker Compose）

1. 启动：

```bash
docker compose up -d
```

2. 访问：

- 后端 Swagger：`http://localhost:8101/swagger-ui.html`
- 后端 OpenAPI JSON：`http://localhost:8101/v3/api-docs`

3. 默认账号：

- username：`admin`
- password：`admin123`

## 本地开发

### 后端

1. 准备依赖：MySQL + Redis
2. 初始化数据库：执行 [001_schema.sql](file:///Users/yinxl/Codes/learnings/user-center/backend/sql/001_schema.sql) 与 [002_data.sql](file:///Users/yinxl/Codes/learnings/user-center/backend/sql/002_data.sql)
3. 启动后端（dev profile 默认启用）：

```bash
cd backend
mvn -q -DskipTests spring-boot:run
```

后端默认端口：`8101`

### 前端

```bash
cd frontend
npm i
npm run dev
```

前端默认端口：`5173`，已在 [vite.config.ts](file:///Users/yinxl/Codes/learnings/user-center/frontend/vite.config.ts) 配置 `/api` 代理到 `http://localhost:8101`。

## 文档

- DDD 分层说明：[ddd.md](file:///Users/yinxl/Codes/learnings/user-center/docs/ddd.md)
- 权限与 JWT 流程：[security.md](file:///Users/yinxl/Codes/learnings/user-center/docs/security.md)

