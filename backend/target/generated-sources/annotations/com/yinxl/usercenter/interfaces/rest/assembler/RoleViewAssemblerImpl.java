package com.yinxl.usercenter.interfaces.rest.assembler;

import com.yinxl.usercenter.application.role.model.RoleView;
import com.yinxl.usercenter.interfaces.rest.vo.RoleVO;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-02-24T23:01:26+0800",
    comments = "version: 1.5.5.Final, compiler: Eclipse JDT (IDE) 3.45.0.v20260128-0750, environment: Java 21.0.9 (Eclipse Adoptium)"
)
@Component
public class RoleViewAssemblerImpl implements RoleViewAssembler {

    @Override
    public RoleVO toVO(RoleView view) {
        if ( view == null ) {
            return null;
        }

        RoleVO roleVO = new RoleVO();

        roleVO.setCode( view.getCode() );
        roleVO.setId( view.getId() );
        roleVO.setName( view.getName() );

        return roleVO;
    }
}
