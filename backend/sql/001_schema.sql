create database if not exists user_center default character set utf8mb4 collate utf8mb4_general_ci;

use user_center;

create table if not exists sys_department (
    id bigint not null auto_increment primary key,
    name varchar(64) not null,
    parent_id bigint not null default 0,
    leader bigint null,
    create_time datetime(6) not null default current_timestamp(6),
    update_time datetime(6) not null default current_timestamp(6) on update current_timestamp(6),
    deleted int not null default 0,
    version bigint not null default 0,
    key idx_parent_id (parent_id)
) engine=InnoDB default charset=utf8mb4;

create table if not exists sys_user (
    id bigint not null auto_increment primary key,
    username varchar(64) not null,
    password varchar(255) not null,
    nickname varchar(64) null,
    email varchar(128) null,
    phone varchar(32) null,
    status int not null default 1,
    department_id bigint null,
    super_admin int not null default 0,
    create_time datetime(6) not null default current_timestamp(6),
    update_time datetime(6) not null default current_timestamp(6) on update current_timestamp(6),
    deleted int not null default 0,
    version bigint not null default 0,
    unique key uk_username (username),
    key idx_department_id (department_id)
) engine=InnoDB default charset=utf8mb4;

create table if not exists sys_role (
    id bigint not null auto_increment primary key,
    name varchar(64) not null,
    code varchar(64) not null,
    create_time datetime(6) not null default current_timestamp(6),
    update_time datetime(6) not null default current_timestamp(6) on update current_timestamp(6),
    deleted int not null default 0,
    version bigint not null default 0,
    unique key uk_role_code (code)
) engine=InnoDB default charset=utf8mb4;

create table if not exists sys_permission (
    id bigint not null auto_increment primary key,
    name varchar(64) not null,
    code varchar(128) not null,
    type varchar(32) null,
    create_time datetime(6) not null default current_timestamp(6),
    update_time datetime(6) not null default current_timestamp(6) on update current_timestamp(6),
    deleted int not null default 0,
    version bigint not null default 0,
    unique key uk_perm_code (code)
) engine=InnoDB default charset=utf8mb4;

create table if not exists sys_menu (
    id bigint not null auto_increment primary key,
    parent_id bigint not null default 0,
    name varchar(64) not null,
    path varchar(255) null,
    component varchar(255) null,
    icon varchar(64) null,
    sort int not null default 0,
    hidden int not null default 0,
    type varchar(32) null,
    permission_code varchar(128) null,
    create_time datetime(6) not null default current_timestamp(6),
    update_time datetime(6) not null default current_timestamp(6) on update current_timestamp(6),
    deleted int not null default 0,
    version bigint not null default 0,
    key idx_parent_id (parent_id),
    key idx_perm_code (permission_code)
) engine=InnoDB default charset=utf8mb4;

create table if not exists sys_user_role_link (
    id bigint not null auto_increment primary key,
    user_id bigint not null,
    role_id bigint not null,
    create_time datetime(6) not null default current_timestamp(6),
    update_time datetime(6) not null default current_timestamp(6) on update current_timestamp(6),
    deleted int not null default 0,
    version bigint not null default 0,
    unique key uk_user_role (user_id, role_id),
    key idx_user_id (user_id),
    key idx_role_id (role_id)
) engine=InnoDB default charset=utf8mb4;

create table if not exists sys_role_permission_link (
    id bigint not null auto_increment primary key,
    role_id bigint not null,
    permission_id bigint not null,
    create_time datetime(6) not null default current_timestamp(6),
    update_time datetime(6) not null default current_timestamp(6) on update current_timestamp(6),
    deleted int not null default 0,
    version bigint not null default 0,
    unique key uk_role_perm (role_id, permission_id),
    key idx_role_id (role_id),
    key idx_permission_id (permission_id)
) engine=InnoDB default charset=utf8mb4;

create table if not exists sys_role_menu_link (
    id bigint not null auto_increment primary key,
    role_id bigint not null,
    menu_id bigint not null,
    create_time datetime(6) not null default current_timestamp(6),
    update_time datetime(6) not null default current_timestamp(6) on update current_timestamp(6),
    deleted int not null default 0,
    version bigint not null default 0,
    unique key uk_role_menu (role_id, menu_id),
    key idx_role_id (role_id),
    key idx_menu_id (menu_id)
) engine=InnoDB default charset=utf8mb4;

