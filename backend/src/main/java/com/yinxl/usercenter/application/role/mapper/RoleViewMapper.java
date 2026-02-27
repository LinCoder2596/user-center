package com.yinxl.usercenter.application.role.mapper;

import com.yinxl.usercenter.application.role.model.RoleView;
import com.yinxl.usercenter.infrastructure.persistence.po.RolePO;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface RoleViewMapper {
    RoleView toView(RolePO po);
}

