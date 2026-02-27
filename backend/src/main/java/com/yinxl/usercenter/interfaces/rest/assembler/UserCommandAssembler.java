package com.yinxl.usercenter.interfaces.rest.assembler;

import com.yinxl.usercenter.application.user.model.AssignRolesCommand;
import com.yinxl.usercenter.application.user.model.CreateUserCommand;
import com.yinxl.usercenter.application.user.model.ResetPasswordCommand;
import com.yinxl.usercenter.application.user.model.UpdateUserCommand;
import com.yinxl.usercenter.interfaces.rest.dto.AssignRolesRequest;
import com.yinxl.usercenter.interfaces.rest.dto.CreateUserRequest;
import com.yinxl.usercenter.interfaces.rest.dto.ResetPasswordRequest;
import com.yinxl.usercenter.interfaces.rest.dto.UpdateUserRequest;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserCommandAssembler {
    CreateUserCommand toCreateCommand(CreateUserRequest request);
    UpdateUserCommand toUpdateCommand(UpdateUserRequest request);
    ResetPasswordCommand toResetPasswordCommand(ResetPasswordRequest request);
    AssignRolesCommand toAssignRolesCommand(AssignRolesRequest request);
}

