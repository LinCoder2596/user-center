package com.yinxl.usercenter.interfaces.rest.assembler;

import com.yinxl.usercenter.infrastructure.persistence.po.MenuPO;
import com.yinxl.usercenter.interfaces.rest.vo.MenuNodeVO;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-02-24T23:01:26+0800",
    comments = "version: 1.5.5.Final, compiler: Eclipse JDT (IDE) 3.45.0.v20260128-0750, environment: Java 21.0.9 (Eclipse Adoptium)"
)
@Component
public class MenuAssemblerImpl implements MenuAssembler {

    @Override
    public MenuNodeVO toNode(MenuPO po) {
        if ( po == null ) {
            return null;
        }

        MenuNodeVO menuNodeVO = new MenuNodeVO();

        menuNodeVO.setComponent( po.getComponent() );
        menuNodeVO.setHidden( po.getHidden() );
        menuNodeVO.setIcon( po.getIcon() );
        menuNodeVO.setId( po.getId() );
        menuNodeVO.setName( po.getName() );
        menuNodeVO.setParentId( po.getParentId() );
        menuNodeVO.setPath( po.getPath() );
        menuNodeVO.setPermissionCode( po.getPermissionCode() );
        menuNodeVO.setSort( po.getSort() );
        menuNodeVO.setType( po.getType() );

        return menuNodeVO;
    }
}
