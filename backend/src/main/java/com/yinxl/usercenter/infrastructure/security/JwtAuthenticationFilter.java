package com.yinxl.usercenter.infrastructure.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jws;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {
    private final JwtUtil jwtUtil;
    private final TokenStore tokenStore;

    public JwtAuthenticationFilter(JwtUtil jwtUtil, TokenStore tokenStore) {
        this.jwtUtil = jwtUtil;
        this.tokenStore = tokenStore;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {
        if (SecurityContextHolder.getContext().getAuthentication() == null) {
            String authHeader = request.getHeader("Authorization");
            if (authHeader != null && authHeader.startsWith("Bearer ")) {
                String token = authHeader.substring(7);
                try {
                    Jws<Claims> jws = jwtUtil.parse(token);
                    Claims claims = jws.getPayload();
                    String jti = claims.getId();
                    if (jti != null && tokenStore.existsAccessJti(jti)) {
                        LoginUser loginUser = fromClaims(claims);
                        UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(
                                loginUser, null, loginUser.getAuthorities());
                        authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                        SecurityContextHolder.getContext().setAuthentication(authentication);
                    }
                } catch (Exception ignored) {
                }
            }
        }
        filterChain.doFilter(request, response);
    }

    private LoginUser fromClaims(Claims claims) {
        Long userId = Long.parseLong(claims.getSubject());
        String username = (String) claims.get("username");
        Long deptId = claims.get("deptId") == null ? null : Long.parseLong(String.valueOf(claims.get("deptId")));
        boolean superAdmin = Boolean.parseBoolean(String.valueOf(claims.getOrDefault("sa", false)));

        Collection<GrantedAuthority> authorities = new ArrayList<>();
        List<String> roles = asStringList(claims.get("roles"));
        for (String role : roles) {
            authorities.add(new SimpleGrantedAuthority("ROLE_" + role));
        }
        List<String> perms = asStringList(claims.get("perms"));
        for (String perm : perms) {
            authorities.add(new SimpleGrantedAuthority(perm));
        }

        if (superAdmin) {
            authorities.add(new SimpleGrantedAuthority("ROLE_SUPER_ADMIN"));
            authorities.add(new SimpleGrantedAuthority("*:*:*"));
        }

        return new LoginUser(userId, deptId, superAdmin, username, "", true, authorities);
    }

    private List<String> asStringList(Object v) {
        if (v == null) {
            return List.of();
        }
        if (v instanceof List<?> list) {
            List<String> r = new ArrayList<>();
            for (Object o : list) {
                if (o != null) {
                    r.add(String.valueOf(o));
                }
            }
            return r;
        }
        return List.of(String.valueOf(v));
    }
}

