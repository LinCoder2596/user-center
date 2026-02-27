package com.yinxl.usercenter.interfaces.rest.assembler;

import com.yinxl.usercenter.application.role.model.AssignRoleMenusCommand;
import com.yinxl.usercenter.application.role.model.AssignRolePermissionsCommand;
import com.yinxl.usercenter.application.role.model.CreateRoleCommand;
import com.yinxl.usercenter.application.role.model.UpdateRoleCommand;
import com.yinxl.usercenter.interfaces.rest.dto.AssignRoleMenusRequest;
import com.yinxl.usercenter.interfaces.rest.dto.AssignRolePermissionsRequest;
import com.yinxl.usercenter.interfaces.rest.dto.CreateRoleRequest;
import com.yinxl.usercenter.interfaces.rest.dto.UpdateRoleRequest;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface RoleCommandAssembler {
    CreateRoleCommand toCreateCommand(CreateRoleRequest request);
    UpdateRoleCommand toUpdateCommand(UpdateRoleRequest request);
    AssignRolePermissionsCommand toAssignRolePermissionsCommand(AssignRolePermissionsRequest request);
    AssignRoleMenusCommand toAssignRoleMenusCommand(AssignRoleMenusRequest request);
}

