package com.yinxl.usercenter.interfaces.rest.assembler;

import com.yinxl.usercenter.application.user.model.UserView;
import com.yinxl.usercenter.interfaces.rest.vo.UserVO;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-02-24T23:01:26+0800",
    comments = "version: 1.5.5.Final, compiler: Eclipse JDT (IDE) 3.45.0.v20260128-0750, environment: Java 21.0.9 (Eclipse Adoptium)"
)
@Component
public class UserViewAssemblerImpl implements UserViewAssembler {

    @Override
    public UserVO toVO(UserView view) {
        if ( view == null ) {
            return null;
        }

        UserVO userVO = new UserVO();

        userVO.setCreateTime( view.getCreateTime() );
        userVO.setDepartmentId( view.getDepartmentId() );
        userVO.setEmail( view.getEmail() );
        userVO.setId( view.getId() );
        userVO.setNickname( view.getNickname() );
        userVO.setPhone( view.getPhone() );
        userVO.setStatus( view.getStatus() );
        userVO.setSuperAdmin( view.getSuperAdmin() );
        userVO.setUpdateTime( view.getUpdateTime() );
        userVO.setUsername( view.getUsername() );

        return userVO;
    }
}
