package com.yinxl.usercenter.interfaces.rest.assembler;

import com.yinxl.usercenter.application.auth.model.RegisterCommand;
import com.yinxl.usercenter.interfaces.rest.dto.RegisterRequest;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-02-24T23:01:26+0800",
    comments = "version: 1.5.5.Final, compiler: Eclipse JDT (IDE) 3.45.0.v20260128-0750, environment: Java 21.0.9 (Eclipse Adoptium)"
)
@Component
public class AuthAssemblerImpl implements AuthAssembler {

    @Override
    public RegisterCommand toRegisterCommand(RegisterRequest request) {
        if ( request == null ) {
            return null;
        }

        RegisterCommand registerCommand = new RegisterCommand();

        registerCommand.setEmail( request.getEmail() );
        registerCommand.setNickname( request.getNickname() );
        registerCommand.setPassword( request.getPassword() );
        registerCommand.setPhone( request.getPhone() );
        registerCommand.setUsername( request.getUsername() );

        return registerCommand;
    }
}
