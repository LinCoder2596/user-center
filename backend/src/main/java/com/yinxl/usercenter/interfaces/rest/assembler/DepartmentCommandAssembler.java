package com.yinxl.usercenter.interfaces.rest.assembler;

import com.yinxl.usercenter.application.department.model.CreateDepartmentCommand;
import com.yinxl.usercenter.application.department.model.UpdateDepartmentCommand;
import com.yinxl.usercenter.interfaces.rest.dto.CreateDepartmentRequest;
import com.yinxl.usercenter.interfaces.rest.dto.UpdateDepartmentRequest;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface DepartmentCommandAssembler {
    CreateDepartmentCommand toCreateCommand(CreateDepartmentRequest request);
    UpdateDepartmentCommand toUpdateCommand(UpdateDepartmentRequest request);
}

