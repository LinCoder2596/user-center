package com.yinxl.usercenter.interfaces.rest.assembler;

import com.yinxl.usercenter.infrastructure.persistence.po.UserPO;
import com.yinxl.usercenter.interfaces.rest.vo.UserVO;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-02-24T23:01:26+0800",
    comments = "version: 1.5.5.Final, compiler: Eclipse JDT (IDE) 3.45.0.v20260128-0750, environment: Java 21.0.9 (Eclipse Adoptium)"
)
@Component
public class UserAssemblerImpl implements UserAssembler {

    @Override
    public UserVO toVO(UserPO po) {
        if ( po == null ) {
            return null;
        }

        UserVO userVO = new UserVO();

        userVO.setCreateTime( po.getCreateTime() );
        userVO.setDepartmentId( po.getDepartmentId() );
        userVO.setEmail( po.getEmail() );
        userVO.setId( po.getId() );
        userVO.setNickname( po.getNickname() );
        userVO.setPhone( po.getPhone() );
        userVO.setStatus( po.getStatus() );
        userVO.setSuperAdmin( po.getSuperAdmin() );
        userVO.setUpdateTime( po.getUpdateTime() );
        userVO.setUsername( po.getUsername() );

        return userVO;
    }
}
