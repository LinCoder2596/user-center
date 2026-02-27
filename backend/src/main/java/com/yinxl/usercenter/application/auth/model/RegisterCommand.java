package com.yinxl.usercenter.application.auth.model;

import lombok.Data;

@Data
public class RegisterCommand {
    private String username;
    private String password;
    private String nickname;
    private String email;
    private String phone;
}

