package com.yinxl.usercenter.interfaces.rest.assembler;

import com.yinxl.usercenter.application.department.model.CreateDepartmentCommand;
import com.yinxl.usercenter.application.department.model.UpdateDepartmentCommand;
import com.yinxl.usercenter.interfaces.rest.dto.CreateDepartmentRequest;
import com.yinxl.usercenter.interfaces.rest.dto.UpdateDepartmentRequest;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-02-24T23:01:26+0800",
    comments = "version: 1.5.5.Final, compiler: Eclipse JDT (IDE) 3.45.0.v20260128-0750, environment: Java 21.0.9 (Eclipse Adoptium)"
)
@Component
public class DepartmentCommandAssemblerImpl implements DepartmentCommandAssembler {

    @Override
    public CreateDepartmentCommand toCreateCommand(CreateDepartmentRequest request) {
        if ( request == null ) {
            return null;
        }

        CreateDepartmentCommand createDepartmentCommand = new CreateDepartmentCommand();

        createDepartmentCommand.setLeader( request.getLeader() );
        createDepartmentCommand.setName( request.getName() );
        createDepartmentCommand.setParentId( request.getParentId() );

        return createDepartmentCommand;
    }

    @Override
    public UpdateDepartmentCommand toUpdateCommand(UpdateDepartmentRequest request) {
        if ( request == null ) {
            return null;
        }

        UpdateDepartmentCommand updateDepartmentCommand = new UpdateDepartmentCommand();

        updateDepartmentCommand.setId( request.getId() );
        updateDepartmentCommand.setLeader( request.getLeader() );
        updateDepartmentCommand.setName( request.getName() );
        updateDepartmentCommand.setParentId( request.getParentId() );

        return updateDepartmentCommand;
    }
}
