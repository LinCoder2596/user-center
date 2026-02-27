package com.yinxl.usercenter.interfaces.rest.assembler;

import com.yinxl.usercenter.application.permission.model.CreatePermissionCommand;
import com.yinxl.usercenter.application.permission.model.UpdatePermissionCommand;
import com.yinxl.usercenter.interfaces.rest.dto.CreatePermissionRequest;
import com.yinxl.usercenter.interfaces.rest.dto.UpdatePermissionRequest;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PermissionCommandAssembler {
    CreatePermissionCommand toCreateCommand(CreatePermissionRequest request);
    UpdatePermissionCommand toUpdateCommand(UpdatePermissionRequest request);
}

