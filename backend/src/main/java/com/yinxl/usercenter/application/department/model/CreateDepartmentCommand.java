package com.yinxl.usercenter.application.department.model;

import lombok.Data;

@Data
public class CreateDepartmentCommand {
    private String name;
    private Long parentId;
    private Long leader;
}

