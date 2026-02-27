package com.yinxl.usercenter.application.user.model;

import lombok.Data;

@Data
public class ResetPasswordCommand {
    private Long userId;
    private String newPassword;
}

