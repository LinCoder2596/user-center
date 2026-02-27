package com.yinxl.usercenter.infrastructure.security;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

@Component("perm")
public class PermissionChecker {
    public boolean has(String permissionCode) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || !(authentication.getPrincipal() instanceof LoginUser loginUser)) {
            return false;
        }
        if (loginUser.isSuperAdmin()) {
            return true;
        }
        return authentication.getAuthorities().stream()
                .anyMatch(a -> permissionCode.equals(a.getAuthority()));
    }
}

