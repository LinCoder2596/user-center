package com.yinxl.usercenter.interfaces.rest.assembler;

import com.yinxl.usercenter.application.permission.model.PermissionView;
import com.yinxl.usercenter.interfaces.rest.vo.PermissionVO;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PermissionViewAssembler {
    PermissionVO toVO(PermissionView view);
}

