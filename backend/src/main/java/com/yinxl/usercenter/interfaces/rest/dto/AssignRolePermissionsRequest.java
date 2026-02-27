package com.yinxl.usercenter.interfaces.rest.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import java.util.List;
import lombok.Data;

@Data
public class AssignRolePermissionsRequest {
    @NotNull
    private Long roleId;
    @NotEmpty
    private List<Long> permissionIds;
}

