package com.yinxl.usercenter.interfaces.rest.assembler;

import com.yinxl.usercenter.application.role.model.AssignRoleMenusCommand;
import com.yinxl.usercenter.application.role.model.AssignRolePermissionsCommand;
import com.yinxl.usercenter.application.role.model.CreateRoleCommand;
import com.yinxl.usercenter.application.role.model.UpdateRoleCommand;
import com.yinxl.usercenter.interfaces.rest.dto.AssignRoleMenusRequest;
import com.yinxl.usercenter.interfaces.rest.dto.AssignRolePermissionsRequest;
import com.yinxl.usercenter.interfaces.rest.dto.CreateRoleRequest;
import com.yinxl.usercenter.interfaces.rest.dto.UpdateRoleRequest;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-02-24T23:01:26+0800",
    comments = "version: 1.5.5.Final, compiler: Eclipse JDT (IDE) 3.45.0.v20260128-0750, environment: Java 21.0.9 (Eclipse Adoptium)"
)
@Component
public class RoleCommandAssemblerImpl implements RoleCommandAssembler {

    @Override
    public CreateRoleCommand toCreateCommand(CreateRoleRequest request) {
        if ( request == null ) {
            return null;
        }

        CreateRoleCommand createRoleCommand = new CreateRoleCommand();

        createRoleCommand.setCode( request.getCode() );
        createRoleCommand.setName( request.getName() );

        return createRoleCommand;
    }

    @Override
    public UpdateRoleCommand toUpdateCommand(UpdateRoleRequest request) {
        if ( request == null ) {
            return null;
        }

        UpdateRoleCommand updateRoleCommand = new UpdateRoleCommand();

        updateRoleCommand.setCode( request.getCode() );
        updateRoleCommand.setId( request.getId() );
        updateRoleCommand.setName( request.getName() );

        return updateRoleCommand;
    }

    @Override
    public AssignRolePermissionsCommand toAssignRolePermissionsCommand(AssignRolePermissionsRequest request) {
        if ( request == null ) {
            return null;
        }

        AssignRolePermissionsCommand assignRolePermissionsCommand = new AssignRolePermissionsCommand();

        List<Long> list = request.getPermissionIds();
        if ( list != null ) {
            assignRolePermissionsCommand.setPermissionIds( new ArrayList<Long>( list ) );
        }
        assignRolePermissionsCommand.setRoleId( request.getRoleId() );

        return assignRolePermissionsCommand;
    }

    @Override
    public AssignRoleMenusCommand toAssignRoleMenusCommand(AssignRoleMenusRequest request) {
        if ( request == null ) {
            return null;
        }

        AssignRoleMenusCommand assignRoleMenusCommand = new AssignRoleMenusCommand();

        List<Long> list = request.getMenuIds();
        if ( list != null ) {
            assignRoleMenusCommand.setMenuIds( new ArrayList<Long>( list ) );
        }
        assignRoleMenusCommand.setRoleId( request.getRoleId() );

        return assignRoleMenusCommand;
    }
}
