package com.yinxl.usercenter.interfaces.rest.assembler;

import com.yinxl.usercenter.application.menu.model.CreateMenuCommand;
import com.yinxl.usercenter.application.menu.model.UpdateMenuCommand;
import com.yinxl.usercenter.interfaces.rest.dto.CreateMenuRequest;
import com.yinxl.usercenter.interfaces.rest.dto.UpdateMenuRequest;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-02-24T23:01:26+0800",
    comments = "version: 1.5.5.Final, compiler: Eclipse JDT (IDE) 3.45.0.v20260128-0750, environment: Java 21.0.9 (Eclipse Adoptium)"
)
@Component
public class MenuCommandAssemblerImpl implements MenuCommandAssembler {

    @Override
    public CreateMenuCommand toCreateCommand(CreateMenuRequest request) {
        if ( request == null ) {
            return null;
        }

        CreateMenuCommand createMenuCommand = new CreateMenuCommand();

        createMenuCommand.setComponent( request.getComponent() );
        createMenuCommand.setHidden( request.getHidden() );
        createMenuCommand.setIcon( request.getIcon() );
        createMenuCommand.setName( request.getName() );
        createMenuCommand.setParentId( request.getParentId() );
        createMenuCommand.setPath( request.getPath() );
        createMenuCommand.setPermissionCode( request.getPermissionCode() );
        createMenuCommand.setSort( request.getSort() );
        createMenuCommand.setType( request.getType() );

        return createMenuCommand;
    }

    @Override
    public UpdateMenuCommand toUpdateCommand(UpdateMenuRequest request) {
        if ( request == null ) {
            return null;
        }

        UpdateMenuCommand updateMenuCommand = new UpdateMenuCommand();

        updateMenuCommand.setComponent( request.getComponent() );
        updateMenuCommand.setHidden( request.getHidden() );
        updateMenuCommand.setIcon( request.getIcon() );
        updateMenuCommand.setId( request.getId() );
        updateMenuCommand.setName( request.getName() );
        updateMenuCommand.setParentId( request.getParentId() );
        updateMenuCommand.setPath( request.getPath() );
        updateMenuCommand.setPermissionCode( request.getPermissionCode() );
        updateMenuCommand.setSort( request.getSort() );
        updateMenuCommand.setType( request.getType() );

        return updateMenuCommand;
    }
}
