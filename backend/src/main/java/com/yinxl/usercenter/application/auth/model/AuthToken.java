package com.yinxl.usercenter.application.auth.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AuthToken {
    private String accessToken;
    private String refreshToken;
    private long expiresInSeconds;
}

