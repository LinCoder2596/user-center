package com.yinxl.usercenter.application.permission.model;

import lombok.Data;

@Data
public class UpdatePermissionCommand {
    private Long id;
    private String name;
    private String code;
    private String type;
}

