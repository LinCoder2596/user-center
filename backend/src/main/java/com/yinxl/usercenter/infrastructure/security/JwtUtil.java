package com.yinxl.usercenter.infrastructure.security;

import com.yinxl.usercenter.infrastructure.config.UserCenterProperties;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jws;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.Date;
import java.util.Map;
import javax.crypto.SecretKey;
import org.springframework.stereotype.Component;

@Component
public class JwtUtil {
    private final UserCenterProperties properties;

    public JwtUtil(UserCenterProperties properties) {
        this.properties = properties;
    }

    public String generateToken(String subject, String jti, long ttlSeconds, Map<String, Object> claims) {
        Instant now = Instant.now();
        Instant exp = now.plusSeconds(ttlSeconds);
        return Jwts.builder()
                .issuer(properties.getJwt().getIssuer())
                .subject(subject)
                .id(jti)
                .issuedAt(Date.from(now))
                .expiration(Date.from(exp))
                .claims(claims)
                .signWith(signKey())
                .compact();
    }

    public Jws<Claims> parse(String token) {
        return Jwts.parser()
                .verifyWith(signKey())
                .requireIssuer(properties.getJwt().getIssuer())
                .build()
                .parseSignedClaims(token);
    }

    private SecretKey signKey() {
        byte[] bytes = properties.getJwt().getSecret().getBytes(StandardCharsets.UTF_8);
        return Keys.hmacShaKeyFor(bytes);
    }
}

