package com.yinxl.usercenter.infrastructure.security;

import java.util.List;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;

public class PermissionCheckerTest {
    @Test
    void hasPermissionWhenAuthorityPresent() {
        LoginUser user = new LoginUser(1L, 1L, false, "u", "", true, List.of(new SimpleGrantedAuthority("system:user:list")));
        SecurityContextHolder.getContext().setAuthentication(new UsernamePasswordAuthenticationToken(user, null, user.getAuthorities()));
        try {
            PermissionChecker checker = new PermissionChecker();
            Assertions.assertTrue(checker.has("system:user:list"));
            Assertions.assertFalse(checker.has("system:user:add"));
        } finally {
            SecurityContextHolder.clearContext();
        }
    }

    @Test
    void hasPermissionWhenSuperAdmin() {
        LoginUser user = new LoginUser(1L, 1L, true, "u", "", true, List.of());
        SecurityContextHolder.getContext().setAuthentication(new UsernamePasswordAuthenticationToken(user, null, user.getAuthorities()));
        try {
            PermissionChecker checker = new PermissionChecker();
            Assertions.assertTrue(checker.has("any:any:any"));
        } finally {
            SecurityContextHolder.clearContext();
        }
    }
}

