package com.yinxl.usercenter.interfaces.rest.assembler;

import com.yinxl.usercenter.application.permission.model.CreatePermissionCommand;
import com.yinxl.usercenter.application.permission.model.UpdatePermissionCommand;
import com.yinxl.usercenter.interfaces.rest.dto.CreatePermissionRequest;
import com.yinxl.usercenter.interfaces.rest.dto.UpdatePermissionRequest;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-02-24T23:01:26+0800",
    comments = "version: 1.5.5.Final, compiler: Eclipse JDT (IDE) 3.45.0.v20260128-0750, environment: Java 21.0.9 (Eclipse Adoptium)"
)
@Component
public class PermissionCommandAssemblerImpl implements PermissionCommandAssembler {

    @Override
    public CreatePermissionCommand toCreateCommand(CreatePermissionRequest request) {
        if ( request == null ) {
            return null;
        }

        CreatePermissionCommand createPermissionCommand = new CreatePermissionCommand();

        createPermissionCommand.setCode( request.getCode() );
        createPermissionCommand.setName( request.getName() );
        createPermissionCommand.setType( request.getType() );

        return createPermissionCommand;
    }

    @Override
    public UpdatePermissionCommand toUpdateCommand(UpdatePermissionRequest request) {
        if ( request == null ) {
            return null;
        }

        UpdatePermissionCommand updatePermissionCommand = new UpdatePermissionCommand();

        updatePermissionCommand.setCode( request.getCode() );
        updatePermissionCommand.setId( request.getId() );
        updatePermissionCommand.setName( request.getName() );
        updatePermissionCommand.setType( request.getType() );

        return updatePermissionCommand;
    }
}
