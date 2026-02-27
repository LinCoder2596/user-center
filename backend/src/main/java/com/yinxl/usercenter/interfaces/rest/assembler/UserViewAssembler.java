package com.yinxl.usercenter.interfaces.rest.assembler;

import com.yinxl.usercenter.application.user.model.UserView;
import com.yinxl.usercenter.interfaces.rest.vo.UserVO;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserViewAssembler {
    UserVO toVO(UserView view);
}

