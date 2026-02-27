package com.yinxl.usercenter.application.auth.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.yinxl.usercenter.application.auth.AuthService;
import com.yinxl.usercenter.application.auth.model.AuthToken;
import com.yinxl.usercenter.application.auth.model.RegisterCommand;
import com.yinxl.usercenter.infrastructure.config.UserCenterProperties;
import com.yinxl.usercenter.infrastructure.persistence.mapper.AuthMapper;
import com.yinxl.usercenter.infrastructure.persistence.mapper.UserMapper;
import com.yinxl.usercenter.infrastructure.persistence.po.UserPO;
import com.yinxl.usercenter.infrastructure.security.JwtUtil;
import com.yinxl.usercenter.infrastructure.security.LoginUser;
import com.yinxl.usercenter.infrastructure.security.TokenStore;
import com.yinxl.usercenter.shared.api.ErrorCode;
import com.yinxl.usercenter.shared.exception.BusinessException;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jws;
import java.time.Duration;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuthServiceImpl implements AuthService {
    private final UserMapper userMapper;
    private final AuthMapper authMapper;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;
    private final TokenStore tokenStore;
    private final UserCenterProperties properties;

    public AuthServiceImpl(UserMapper userMapper,
                           AuthMapper authMapper,
                           PasswordEncoder passwordEncoder,
                           AuthenticationManager authenticationManager,
                           JwtUtil jwtUtil,
                           TokenStore tokenStore,
                           UserCenterProperties properties) {
        this.userMapper = userMapper;
        this.authMapper = authMapper;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.jwtUtil = jwtUtil;
        this.tokenStore = tokenStore;
        this.properties = properties;
    }

    @Override
    @Transactional
    public Long register(RegisterCommand command) {
        Long cnt = userMapper.selectCount(new LambdaQueryWrapper<UserPO>()
                .eq(UserPO::getUsername, command.getUsername())
                .eq(UserPO::getDeleted, 0));
        if (cnt != null && cnt > 0) {
            throw new BusinessException(ErrorCode.BIZ_ERROR, "用户名已存在");
        }
        UserPO user = new UserPO();
        user.setUsername(command.getUsername());
        user.setPassword(passwordEncoder.encode(command.getPassword()));
        user.setNickname(command.getNickname());
        user.setEmail(command.getEmail());
        user.setPhone(command.getPhone());
        user.setStatus(1);
        user.setSuperAdmin(0);
        user.setDeleted(0);
        userMapper.insert(user);
        return user.getId();
    }

    @Override
    public AuthToken login(String username, String password) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(username, password)
        );
        LoginUser principal = (LoginUser) authentication.getPrincipal();

        String jti = UUID.randomUUID().toString();
        long accessTtl = properties.getJwt().getAccessTokenTtlSeconds();
        String accessToken = jwtUtil.generateToken(
                String.valueOf(principal.getUserId()),
                jti,
                accessTtl,
                buildClaims(principal, principal.getAuthorities())
        );
        tokenStore.storeAccessJti(jti, Duration.ofSeconds(accessTtl));

        String refreshToken = UUID.randomUUID().toString().replace("-", "");
        long refreshTtl = properties.getJwt().getRefreshTokenTtlSeconds();
        tokenStore.storeRefreshToken(refreshToken, principal.getUserId(), Duration.ofSeconds(refreshTtl));

        return new AuthToken(accessToken, refreshToken, accessTtl);
    }

    @Override
    public AuthToken refresh(String refreshToken) {
        Long userId = tokenStore.getUserIdByRefreshToken(refreshToken)
                .orElseThrow(() -> new BusinessException(ErrorCode.UNAUTHORIZED));

        UserPO user = userMapper.selectOne(new LambdaQueryWrapper<UserPO>()
                .eq(UserPO::getId, userId)
                .eq(UserPO::getDeleted, 0)
                .last("limit 1"));
        if (user == null || user.getStatus() == null || user.getStatus() != 1) {
            throw new BusinessException(ErrorCode.UNAUTHORIZED);
        }

        boolean superAdmin = user.getSuperAdmin() != null && user.getSuperAdmin() == 1;
        List<GrantedAuthority> authorities = new ArrayList<>();
        List<String> roleCodes = superAdmin ? List.of("SUPER_ADMIN") : authMapper.selectRoleCodesByUserId(userId);
        for (String role : roleCodes) {
            authorities.add(() -> "ROLE_" + role);
        }
        List<String> permCodes = superAdmin ? List.of("*:*:*") : authMapper.selectPermissionCodesByUserId(userId);
        for (String perm : permCodes) {
            authorities.add(() -> perm);
        }

        LoginUser loginUser = new LoginUser(userId, user.getDepartmentId(), superAdmin, user.getUsername(), "", true, authorities);

        tokenStore.deleteRefreshToken(refreshToken);

        String jti = UUID.randomUUID().toString();
        long accessTtl = properties.getJwt().getAccessTokenTtlSeconds();
        String accessToken = jwtUtil.generateToken(
                String.valueOf(loginUser.getUserId()),
                jti,
                accessTtl,
                buildClaims(loginUser, authorities)
        );
        tokenStore.storeAccessJti(jti, Duration.ofSeconds(accessTtl));

        String newRefreshToken = UUID.randomUUID().toString().replace("-", "");
        long refreshTtl = properties.getJwt().getRefreshTokenTtlSeconds();
        tokenStore.storeRefreshToken(newRefreshToken, loginUser.getUserId(), Duration.ofSeconds(refreshTtl));

        return new AuthToken(accessToken, newRefreshToken, accessTtl);
    }

    @Override
    public void logout(String accessToken) {
        if (accessToken == null || accessToken.isBlank()) {
            return;
        }
        try {
            Jws<Claims> jws = jwtUtil.parse(accessToken);
            String jti = jws.getPayload().getId();
            if (jti != null) {
                tokenStore.deleteAccessJti(jti);
            }
        } catch (Exception ignored) {
        }
    }

    private Map<String, Object> buildClaims(LoginUser principal, Iterable<? extends GrantedAuthority> authorities) {
        Map<String, Object> claims = new HashMap<>();
        claims.put("username", principal.getUsername());
        claims.put("deptId", principal.getDepartmentId());
        claims.put("sa", principal.isSuperAdmin());

        List<String> roles = new ArrayList<>();
        List<String> perms = new ArrayList<>();
        for (GrantedAuthority a : authorities) {
            String v = a.getAuthority();
            if (v == null) {
                continue;
            }
            if (v.startsWith("ROLE_")) {
                roles.add(v.substring(5));
            } else {
                perms.add(v);
            }
        }
        claims.put("roles", roles);
        claims.put("perms", perms);
        return claims;
    }
}

