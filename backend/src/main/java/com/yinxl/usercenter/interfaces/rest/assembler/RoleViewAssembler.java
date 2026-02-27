package com.yinxl.usercenter.interfaces.rest.assembler;

import com.yinxl.usercenter.application.role.model.RoleView;
import com.yinxl.usercenter.interfaces.rest.vo.RoleVO;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface RoleViewAssembler {
    RoleVO toVO(RoleView view);
}

