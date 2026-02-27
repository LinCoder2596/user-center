package com.yinxl.usercenter.application.permission.mapper;

import com.yinxl.usercenter.application.permission.model.PermissionView;
import com.yinxl.usercenter.infrastructure.persistence.po.PermissionPO;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-02-24T23:01:26+0800",
    comments = "version: 1.5.5.Final, compiler: Eclipse JDT (IDE) 3.45.0.v20260128-0750, environment: Java 21.0.9 (Eclipse Adoptium)"
)
@Component
public class PermissionViewMapperImpl implements PermissionViewMapper {

    @Override
    public PermissionView toView(PermissionPO po) {
        if ( po == null ) {
            return null;
        }

        PermissionView permissionView = new PermissionView();

        permissionView.setCode( po.getCode() );
        permissionView.setId( po.getId() );
        permissionView.setName( po.getName() );
        permissionView.setType( po.getType() );

        return permissionView;
    }
}
