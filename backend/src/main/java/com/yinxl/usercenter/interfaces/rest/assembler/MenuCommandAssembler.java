package com.yinxl.usercenter.interfaces.rest.assembler;

import com.yinxl.usercenter.application.menu.model.CreateMenuCommand;
import com.yinxl.usercenter.application.menu.model.UpdateMenuCommand;
import com.yinxl.usercenter.interfaces.rest.dto.CreateMenuRequest;
import com.yinxl.usercenter.interfaces.rest.dto.UpdateMenuRequest;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface MenuCommandAssembler {
    CreateMenuCommand toCreateCommand(CreateMenuRequest request);
    UpdateMenuCommand toUpdateCommand(UpdateMenuRequest request);
}

