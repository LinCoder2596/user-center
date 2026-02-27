use user_center;

insert into sys_department (id, name, parent_id, leader, deleted, version)
values (1, '总部', 0, null, 0, 0)
on duplicate key update name = values(name);

insert into sys_user (id, username, password, nickname, email, phone, status, department_id, super_admin, deleted, version)
values (1, 'admin', '$2y$10$ql294tyVX5epXt1XEdg5bu0TMtFUBwez/ysdeeFlA9iQivs6H2MIm', '超级管理员', null, null, 1, 1, 1, 0, 0)
on duplicate key update username = values(username);

insert into sys_role (id, name, code, deleted, version)
values (1, '管理员', 'ADMIN', 0, 0)
on duplicate key update code = values(code);

insert ignore into sys_user_role_link (user_id, role_id, deleted, version)
values (1, 1, 0, 0);

insert into sys_permission (id, name, code, type, deleted, version) values
    (1, '用户-列表', 'system:user:list', 'api', 0, 0),
    (2, '用户-新增', 'system:user:add', 'api', 0, 0),
    (3, '用户-编辑', 'system:user:edit', 'api', 0, 0),
    (4, '用户-删除', 'system:user:delete', 'api', 0, 0),
    (5, '用户-重置密码', 'system:user:resetPwd', 'api', 0, 0),
    (6, '用户-分配角色', 'system:user:assignRole', 'api', 0, 0),
    (7, '部门-列表', 'system:dept:list', 'api', 0, 0),
    (8, '部门-新增', 'system:dept:add', 'api', 0, 0),
    (9, '部门-编辑', 'system:dept:edit', 'api', 0, 0),
    (10, '部门-删除', 'system:dept:delete', 'api', 0, 0),
    (11, '菜单-列表', 'system:menu:list', 'api', 0, 0),
    (12, '菜单-新增', 'system:menu:add', 'api', 0, 0),
    (13, '菜单-编辑', 'system:menu:edit', 'api', 0, 0),
    (14, '菜单-删除', 'system:menu:delete', 'api', 0, 0),
    (15, '角色-列表', 'system:role:list', 'api', 0, 0),
    (16, '角色-新增', 'system:role:add', 'api', 0, 0),
    (17, '角色-编辑', 'system:role:edit', 'api', 0, 0),
    (18, '角色-删除', 'system:role:delete', 'api', 0, 0),
    (19, '角色-分配权限', 'system:role:assignPerm', 'api', 0, 0),
    (20, '角色-分配菜单', 'system:role:assignMenu', 'api', 0, 0),
    (21, '权限-列表', 'system:perm:list', 'api', 0, 0),
    (22, '权限-新增', 'system:perm:add', 'api', 0, 0),
    (23, '权限-编辑', 'system:perm:edit', 'api', 0, 0),
    (24, '权限-删除', 'system:perm:delete', 'api', 0, 0)
on duplicate key update name = values(name), type = values(type), deleted = values(deleted);

insert ignore into sys_role_permission_link (role_id, permission_id, deleted, version)
select 1, p.id, 0, 0 from sys_permission p where p.deleted = 0;

insert into sys_menu (id, parent_id, name, path, component, icon, sort, hidden, type, permission_code, deleted, version) values
    (1, 0, '系统管理', '/system', null, 'Setting', 1, 0, 'dir', null, 0, 0),
    (2, 1, '用户管理', '/system/users', 'system/users/index', 'User', 1, 0, 'menu', 'system:user:list', 0, 0),
    (3, 1, '角色管理', '/system/roles', 'system/roles/index', 'UserFilled', 2, 0, 'menu', 'system:role:list', 0, 0),
    (4, 1, '权限管理', '/system/perms', 'system/perms/index', 'Lock', 3, 0, 'menu', 'system:perm:list', 0, 0),
    (5, 1, '菜单管理', '/system/menus', 'system/menus/index', 'Menu', 4, 0, 'menu', 'system:menu:list', 0, 0),
    (6, 1, '部门管理', '/system/depts', 'system/depts/index', 'OfficeBuilding', 5, 0, 'menu', 'system:dept:list', 0, 0)
on duplicate key update name = values(name), path = values(path), component = values(component), permission_code = values(permission_code);

insert ignore into sys_role_menu_link (role_id, menu_id, deleted, version)
select 1, m.id, 0, 0 from sys_menu m where m.deleted = 0;

