package com.yinxl.usercenter.application.department.model;

import lombok.Data;

@Data
public class UpdateDepartmentCommand {
    private Long id;
    private String name;
    private Long parentId;
    private Long leader;
}

