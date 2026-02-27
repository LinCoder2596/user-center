package com.yinxl.usercenter.infrastructure.security;

import java.time.Duration;
import java.util.Optional;

public interface TokenStore {
    void storeAccessJti(String jti, Duration ttl);
    boolean existsAccessJti(String jti);
    void deleteAccessJti(String jti);

    void storeRefreshToken(String refreshToken, Long userId, Duration ttl);
    Optional<Long> getUserIdByRefreshToken(String refreshToken);
    void deleteRefreshToken(String refreshToken);
}

