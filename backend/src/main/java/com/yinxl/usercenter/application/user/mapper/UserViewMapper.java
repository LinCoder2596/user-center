package com.yinxl.usercenter.application.user.mapper;

import com.yinxl.usercenter.application.user.model.UserView;
import com.yinxl.usercenter.infrastructure.persistence.po.UserPO;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserViewMapper {
    UserView toView(UserPO po);
}

