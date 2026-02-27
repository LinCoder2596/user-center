package com.yinxl.usercenter.application.user.model;

import lombok.Data;

@Data
public class CreateUserCommand {
    private String username;
    private String password;
    private String nickname;
    private String email;
    private String phone;
    private Integer status;
    private Long departmentId;
}

