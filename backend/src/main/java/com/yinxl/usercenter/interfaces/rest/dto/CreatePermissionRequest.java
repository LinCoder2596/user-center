package com.yinxl.usercenter.interfaces.rest.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CreatePermissionRequest {
    @NotBlank
    private String name;
    @NotBlank
    private String code;
    private String type;
}

