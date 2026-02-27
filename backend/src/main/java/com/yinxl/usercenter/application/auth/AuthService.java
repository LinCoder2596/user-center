package com.yinxl.usercenter.application.auth;

import com.yinxl.usercenter.application.auth.model.AuthToken;
import com.yinxl.usercenter.application.auth.model.RegisterCommand;

public interface AuthService {
    Long register(RegisterCommand command);
    AuthToken login(String username, String password);
    AuthToken refresh(String refreshToken);
    void logout(String accessToken);
}
