package com.yinxl.usercenter.infrastructure.persistence.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface AuthMapper {
    @Select("""
            select r.code
            from sys_user_role_link ur
            join sys_role r on r.id = ur.role_id and r.deleted = 0
            where ur.user_id = #{userId} and ur.deleted = 0
            """)
    List<String> selectRoleCodesByUserId(@Param("userId") Long userId);

    @Select("""
            select distinct p.code
            from sys_user_role_link ur
            join sys_role_permission_link rp on rp.role_id = ur.role_id and rp.deleted = 0
            join sys_permission p on p.id = rp.permission_id and p.deleted = 0
            where ur.user_id = #{userId} and ur.deleted = 0
            """)
    List<String> selectPermissionCodesByUserId(@Param("userId") Long userId);
}

