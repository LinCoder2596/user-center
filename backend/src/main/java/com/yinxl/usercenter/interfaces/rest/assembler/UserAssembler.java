package com.yinxl.usercenter.interfaces.rest.assembler;

import com.yinxl.usercenter.infrastructure.persistence.po.UserPO;
import com.yinxl.usercenter.interfaces.rest.vo.UserVO;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserAssembler {
    UserVO toVO(UserPO po);
}

