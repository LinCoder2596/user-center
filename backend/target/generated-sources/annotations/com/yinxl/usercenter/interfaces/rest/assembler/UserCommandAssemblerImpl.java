package com.yinxl.usercenter.interfaces.rest.assembler;

import com.yinxl.usercenter.application.user.model.AssignRolesCommand;
import com.yinxl.usercenter.application.user.model.CreateUserCommand;
import com.yinxl.usercenter.application.user.model.ResetPasswordCommand;
import com.yinxl.usercenter.application.user.model.UpdateUserCommand;
import com.yinxl.usercenter.interfaces.rest.dto.AssignRolesRequest;
import com.yinxl.usercenter.interfaces.rest.dto.CreateUserRequest;
import com.yinxl.usercenter.interfaces.rest.dto.ResetPasswordRequest;
import com.yinxl.usercenter.interfaces.rest.dto.UpdateUserRequest;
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
public class UserCommandAssemblerImpl implements UserCommandAssembler {

    @Override
    public CreateUserCommand toCreateCommand(CreateUserRequest request) {
        if ( request == null ) {
            return null;
        }

        CreateUserCommand createUserCommand = new CreateUserCommand();

        createUserCommand.setDepartmentId( request.getDepartmentId() );
        createUserCommand.setEmail( request.getEmail() );
        createUserCommand.setNickname( request.getNickname() );
        createUserCommand.setPassword( request.getPassword() );
        createUserCommand.setPhone( request.getPhone() );
        createUserCommand.setStatus( request.getStatus() );
        createUserCommand.setUsername( request.getUsername() );

        return createUserCommand;
    }

    @Override
    public UpdateUserCommand toUpdateCommand(UpdateUserRequest request) {
        if ( request == null ) {
            return null;
        }

        UpdateUserCommand updateUserCommand = new UpdateUserCommand();

        updateUserCommand.setDepartmentId( request.getDepartmentId() );
        updateUserCommand.setEmail( request.getEmail() );
        updateUserCommand.setId( request.getId() );
        updateUserCommand.setNickname( request.getNickname() );
        updateUserCommand.setPhone( request.getPhone() );
        updateUserCommand.setStatus( request.getStatus() );

        return updateUserCommand;
    }

    @Override
    public ResetPasswordCommand toResetPasswordCommand(ResetPasswordRequest request) {
        if ( request == null ) {
            return null;
        }

        ResetPasswordCommand resetPasswordCommand = new ResetPasswordCommand();

        resetPasswordCommand.setNewPassword( request.getNewPassword() );
        resetPasswordCommand.setUserId( request.getUserId() );

        return resetPasswordCommand;
    }

    @Override
    public AssignRolesCommand toAssignRolesCommand(AssignRolesRequest request) {
        if ( request == null ) {
            return null;
        }

        AssignRolesCommand assignRolesCommand = new AssignRolesCommand();

        List<Long> list = request.getRoleIds();
        if ( list != null ) {
            assignRolesCommand.setRoleIds( new ArrayList<Long>( list ) );
        }
        assignRolesCommand.setUserId( request.getUserId() );

        return assignRolesCommand;
    }
}
