package com.yinxl.usercenter.infrastructure.security;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.yinxl.usercenter.infrastructure.persistence.mapper.AuthMapper;
import com.yinxl.usercenter.infrastructure.persistence.mapper.UserMapper;
import com.yinxl.usercenter.infrastructure.persistence.po.UserPO;
import java.util.ArrayList;
import java.util.List;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {
    private final UserMapper userMapper;
    private final AuthMapper authMapper;

    public UserDetailsServiceImpl(UserMapper userMapper, AuthMapper authMapper) {
        this.userMapper = userMapper;
        this.authMapper = authMapper;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        UserPO user = userMapper.selectOne(new LambdaQueryWrapper<UserPO>()
                .eq(UserPO::getUsername, username)
                .eq(UserPO::getDeleted, 0)
                .last("limit 1"));
        if (user == null) {
            throw new UsernameNotFoundException("user not found");
        }

        boolean enabled = user.getStatus() != null && user.getStatus() == 1;
        boolean superAdmin = user.getSuperAdmin() != null && user.getSuperAdmin() == 1;

        List<GrantedAuthority> authorities = new ArrayList<>();
        if (superAdmin) {
            authorities.add(new SimpleGrantedAuthority("ROLE_SUPER_ADMIN"));
            authorities.add(new SimpleGrantedAuthority("*:*:*"));
        } else {
            List<String> roles = authMapper.selectRoleCodesByUserId(user.getId());
            for (String role : roles) {
                authorities.add(new SimpleGrantedAuthority("ROLE_" + role));
            }
            List<String> perms = authMapper.selectPermissionCodesByUserId(user.getId());
            for (String perm : perms) {
                authorities.add(new SimpleGrantedAuthority(perm));
            }
        }

        return new LoginUser(
                user.getId(),
                user.getDepartmentId(),
                superAdmin,
                user.getUsername(),
                user.getPassword(),
                enabled,
                authorities
        );
    }
}

