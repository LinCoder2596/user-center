package com.yinxl.usercenter.infrastructure.security;

import java.time.Duration;
import java.util.Optional;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;

@Component
public class RedisTokenStore implements TokenStore {
    private static final String KEY_ACCESS_JTI_PREFIX = "uc:access:jti:";
    private static final String KEY_REFRESH_PREFIX = "uc:refresh:";

    private final StringRedisTemplate redisTemplate;

    public RedisTokenStore(StringRedisTemplate redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    @Override
    public void storeAccessJti(String jti, Duration ttl) {
        redisTemplate.opsForValue().set(KEY_ACCESS_JTI_PREFIX + jti, "1", ttl);
    }

    @Override
    public boolean existsAccessJti(String jti) {
        Boolean exists = redisTemplate.hasKey(KEY_ACCESS_JTI_PREFIX + jti);
        return Boolean.TRUE.equals(exists);
    }

    @Override
    public void deleteAccessJti(String jti) {
        redisTemplate.delete(KEY_ACCESS_JTI_PREFIX + jti);
    }

    @Override
    public void storeRefreshToken(String refreshToken, Long userId, Duration ttl) {
        redisTemplate.opsForValue().set(KEY_REFRESH_PREFIX + refreshToken, String.valueOf(userId), ttl);
    }

    @Override
    public Optional<Long> getUserIdByRefreshToken(String refreshToken) {
        String v = redisTemplate.opsForValue().get(KEY_REFRESH_PREFIX + refreshToken);
        if (v == null || v.isBlank()) {
            return Optional.empty();
        }
        return Optional.of(Long.parseLong(v));
    }

    @Override
    public void deleteRefreshToken(String refreshToken) {
        redisTemplate.delete(KEY_REFRESH_PREFIX + refreshToken);
    }
}

