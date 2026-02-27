package com.yinxl.usercenter.interfaces.rest.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class UpdateMenuRequest {
    @NotNull
    private Long id;
    private Long parentId;
    @NotBlank
    private String name;
    private String path;
    private String component;
    private String icon;
    private Integer sort;
    private Integer hidden;
    private String type;
    private String permissionCode;
}

