package com.yinxl.usercenter.application.user.mapper;

import com.yinxl.usercenter.application.user.model.UserView;
import com.yinxl.usercenter.infrastructure.persistence.po.UserPO;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-02-24T23:01:26+0800",
    comments = "version: 1.5.5.Final, compiler: Eclipse JDT (IDE) 3.45.0.v20260128-0750, environment: Java 21.0.9 (Eclipse Adoptium)"
)
@Component
public class UserViewMapperImpl implements UserViewMapper {

    @Override
    public UserView toView(UserPO po) {
        if ( po == null ) {
            return null;
        }

        UserView userView = new UserView();

        userView.setCreateTime( po.getCreateTime() );
        userView.setDepartmentId( po.getDepartmentId() );
        userView.setEmail( po.getEmail() );
        userView.setId( po.getId() );
        userView.setNickname( po.getNickname() );
        userView.setPhone( po.getPhone() );
        userView.setStatus( po.getStatus() );
        userView.setSuperAdmin( po.getSuperAdmin() );
        userView.setUpdateTime( po.getUpdateTime() );
        userView.setUsername( po.getUsername() );

        return userView;
    }
}
