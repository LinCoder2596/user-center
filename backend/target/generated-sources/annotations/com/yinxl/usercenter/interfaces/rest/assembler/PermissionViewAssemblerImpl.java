package com.yinxl.usercenter.interfaces.rest.assembler;

import com.yinxl.usercenter.application.permission.model.PermissionView;
import com.yinxl.usercenter.interfaces.rest.vo.PermissionVO;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-02-24T23:01:26+0800",
    comments = "version: 1.5.5.Final, compiler: Eclipse JDT (IDE) 3.45.0.v20260128-0750, environment: Java 21.0.9 (Eclipse Adoptium)"
)
@Component
public class PermissionViewAssemblerImpl implements PermissionViewAssembler {

    @Override
    public PermissionVO toVO(PermissionView view) {
        if ( view == null ) {
            return null;
        }

        PermissionVO permissionVO = new PermissionVO();

        permissionVO.setCode( view.getCode() );
        permissionVO.setId( view.getId() );
        permissionVO.setName( view.getName() );
        permissionVO.setType( view.getType() );

        return permissionVO;
    }
}
