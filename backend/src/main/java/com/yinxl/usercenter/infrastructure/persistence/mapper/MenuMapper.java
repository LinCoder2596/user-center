package com.yinxl.usercenter.infrastructure.persistence.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.yinxl.usercenter.infrastructure.persistence.po.MenuPO;
import java.util.List;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface MenuMapper extends BaseMapper<MenuPO> {
    @Select("""
            select distinct m.*
            from sys_user_role_link ur
            join sys_role_menu_link rm on rm.role_id = ur.role_id and rm.deleted = 0
            join sys_menu m on m.id = rm.menu_id and m.deleted = 0
            where ur.user_id = #{userId} and ur.deleted = 0
            order by m.sort asc, m.id asc
            """)
    List<MenuPO> selectMenusByUserId(@Param("userId") Long userId);
}

