# DDD 分层说明

本项目采用 DDD 风格的分层结构，强调职责边界清晰，便于后续拆分为微服务或做模块化演进。

## 分层与职责

- interfaces（接口层）
  - 对外暴露 REST API（Controller）
  - 负责 DTO/VO 定义与参数校验（Jakarta Validation）
  - 通过 MapStruct 将 DTO 转换为应用层 Command/Query
- application（应用层）
  - 编排用例（Service）
  - 处理事务边界（通常在应用服务上开启事务）
  - 承接安全上下文（当前用户、部门数据权限约束等）
  - 不直接输出 HTTP/JSON 结构
- infrastructure（基础设施层）
  - MyBatis-Plus Mapper 与 PO（数据库映射）
  - 安全相关实现（Spring Security、JWT、Redis 登录态）
  - 三方资源接入（Redis、MySQL、配置等）
- shared（共享层）
  - Result 统一返回结构、错误码
  - 通用异常（BusinessException）

## 代码组织

- 认证鉴权：`infrastructure/security`
- 业务模块用例：`application/*`
- API：`interfaces/rest/*`
- 数据模型：`infrastructure/persistence/po`、`infrastructure/persistence/mapper`

## 数据权限（部门隔离）

用户列表分页接口在应用层进行部门范围约束：非超级管理员仅能查询本部门及子部门用户，避免在 Controller 层散落数据权限逻辑。

