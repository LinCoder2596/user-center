package com.yinxl.usercenter.application.role.model;

import lombok.Data;

@Data
public class UpdateRoleCommand {
    private Long id;
    private String name;
    private String code;
}

