package com.yinxl.usercenter.interfaces.rest.assembler;

import com.yinxl.usercenter.application.auth.model.RegisterCommand;
import com.yinxl.usercenter.interfaces.rest.dto.RegisterRequest;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface AuthAssembler {
    RegisterCommand toRegisterCommand(RegisterRequest request);
}

