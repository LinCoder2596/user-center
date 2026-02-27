package com.yinxl.usercenter.application.user.model;

import lombok.Data;

@Data
public class UpdateUserCommand {
    private Long id;
    private String nickname;
    private String email;
    private String phone;
    private Integer status;
    private Long departmentId;
}

