package com.yinxl.usercenter.infrastructure.security;

import com.yinxl.usercenter.infrastructure.config.UserCenterProperties;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jws;
import java.util.Map;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class JwtUtilTest {
    @Test
    void generateAndParse() {
        UserCenterProperties properties = new UserCenterProperties();
        properties.getJwt().setIssuer("user-center");
        properties.getJwt().setSecret("unit-test-secret-unit-test-secret-unit-test-secret");
        JwtUtil jwtUtil = new JwtUtil(properties);

        String token = jwtUtil.generateToken("1", "jti-1", 60, Map.of("username", "admin"));
        Jws<Claims> jws = jwtUtil.parse(token);

        Assertions.assertEquals("1", jws.getPayload().getSubject());
        Assertions.assertEquals("jti-1", jws.getPayload().getId());
        Assertions.assertEquals("admin", jws.getPayload().get("username", String.class));
    }
}

