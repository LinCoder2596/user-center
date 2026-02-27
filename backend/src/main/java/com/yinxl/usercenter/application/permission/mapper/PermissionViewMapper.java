package com.yinxl.usercenter.application.permission.mapper;

import com.yinxl.usercenter.application.permission.model.PermissionView;
import com.yinxl.usercenter.infrastructure.persistence.po.PermissionPO;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PermissionViewMapper {
    PermissionView toView(PermissionPO po);
}

