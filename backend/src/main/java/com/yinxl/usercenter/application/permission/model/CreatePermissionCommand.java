package com.yinxl.usercenter.application.permission.model;

import lombok.Data;

@Data
public class CreatePermissionCommand {
    private String name;
    private String code;
    private String type;
}

