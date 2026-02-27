package com.yinxl.usercenter.interfaces.rest.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class UpdateDepartmentRequest {
    @NotNull
    private Long id;
    @NotBlank
    private String name;
    private Long parentId;
    private Long leader;
}

