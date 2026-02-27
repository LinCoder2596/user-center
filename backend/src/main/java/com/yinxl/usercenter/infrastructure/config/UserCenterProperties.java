package com.yinxl.usercenter.infrastructure.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Data
@Configuration
@ConfigurationProperties(prefix = "user-center")
public class UserCenterProperties {
    private Jwt jwt = new Jwt();

    @Data
    public static class Jwt {
        private String issuer;
        private String secret;
        private long accessTokenTtlSeconds;
        private long refreshTokenTtlSeconds;
    }
}

