package com.yinxl.usercenter.interfaces.rest.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CreateDepartmentRequest {
    @NotBlank
    private String name;
    private Long parentId;
    private Long leader;
}

