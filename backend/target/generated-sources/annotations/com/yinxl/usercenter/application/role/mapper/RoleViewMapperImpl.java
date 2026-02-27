package com.yinxl.usercenter.application.role.mapper;

import com.yinxl.usercenter.application.role.model.RoleView;
import com.yinxl.usercenter.infrastructure.persistence.po.RolePO;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-02-24T23:01:26+0800",
    comments = "version: 1.5.5.Final, compiler: Eclipse JDT (IDE) 3.45.0.v20260128-0750, environment: Java 21.0.9 (Eclipse Adoptium)"
)
@Component
public class RoleViewMapperImpl implements RoleViewMapper {

    @Override
    public RoleView toView(RolePO po) {
        if ( po == null ) {
            return null;
        }

        RoleView roleView = new RoleView();

        roleView.setCode( po.getCode() );
        roleView.setId( po.getId() );
        roleView.setName( po.getName() );

        return roleView;
    }
}
