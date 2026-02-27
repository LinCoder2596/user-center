package com.yinxl.usercenter.interfaces.rest;

import com.yinxl.usercenter.application.auth.AuthService;
import com.yinxl.usercenter.application.auth.model.AuthToken;
import com.yinxl.usercenter.application.auth.model.RegisterCommand;
import com.yinxl.usercenter.application.menu.MenuService;
import com.yinxl.usercenter.infrastructure.persistence.po.MenuPO;
import com.yinxl.usercenter.infrastructure.security.LoginUser;
import com.yinxl.usercenter.interfaces.rest.assembler.AuthAssembler;
import com.yinxl.usercenter.interfaces.rest.assembler.MenuAssembler;
import com.yinxl.usercenter.interfaces.rest.dto.LoginRequest;
import com.yinxl.usercenter.interfaces.rest.dto.RefreshTokenRequest;
import com.yinxl.usercenter.interfaces.rest.dto.RegisterRequest;
import com.yinxl.usercenter.interfaces.rest.vo.CurrentUserResponse;
import com.yinxl.usercenter.interfaces.rest.vo.MenuNodeVO;
import com.yinxl.usercenter.interfaces.rest.vo.TokenResponse;
import com.yinxl.usercenter.shared.api.Result;
import jakarta.validation.Valid;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final AuthService authService;
    private final AuthAssembler authAssembler;
    private final MenuService menuService;
    private final MenuAssembler menuAssembler;

    public AuthController(AuthService authService,
                          AuthAssembler authAssembler,
                          MenuService menuService,
                          MenuAssembler menuAssembler) {
        this.authService = authService;
        this.authAssembler = authAssembler;
        this.menuService = menuService;
        this.menuAssembler = menuAssembler;
    }

    @PostMapping("/register")
    public Result<Long> register(@Valid @RequestBody RegisterRequest request) {
        RegisterCommand command = authAssembler.toRegisterCommand(request);
        return Result.ok(authService.register(command));
    }

    @PostMapping("/login")
    public Result<TokenResponse> login(@Valid @RequestBody LoginRequest request) {
        AuthToken token = authService.login(request.getUsername(), request.getPassword());
        return Result.ok(new TokenResponse(token.getAccessToken(), token.getRefreshToken(), token.getExpiresInSeconds()));
    }

    @PostMapping("/refresh")
    public Result<TokenResponse> refresh(@Valid @RequestBody RefreshTokenRequest request) {
        AuthToken token = authService.refresh(request.getRefreshToken());
        return Result.ok(new TokenResponse(token.getAccessToken(), token.getRefreshToken(), token.getExpiresInSeconds()));
    }

    @PostMapping("/logout")
    public Result<Void> logout(@RequestHeader(value = "Authorization", required = false) String authorization) {
        String token = null;
        if (authorization != null && authorization.startsWith("Bearer ")) {
            token = authorization.substring(7);
        }
        authService.logout(token);
        return Result.ok(null);
    }

    @GetMapping("/me")
    public Result<CurrentUserResponse> me() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || !(auth.getPrincipal() instanceof LoginUser loginUser)) {
            return Result.ok(null);
        }
        List<String> roles = new ArrayList<>();
        List<String> perms = new ArrayList<>();
        for (GrantedAuthority a : loginUser.getAuthorities()) {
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
        return Result.ok(new CurrentUserResponse(
                loginUser.getUserId(),
                loginUser.getUsername(),
                null,
                loginUser.getDepartmentId(),
                loginUser.isSuperAdmin(),
                roles,
                perms
        ));
    }

    @GetMapping("/menus")
    public Result<List<MenuNodeVO>> menus() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || !(auth.getPrincipal() instanceof LoginUser loginUser)) {
            return Result.ok(List.of());
        }
        List<MenuPO> list = menuService.listByUser(loginUser.getUserId(), loginUser.isSuperAdmin());
        Map<Long, MenuNodeVO> map = new HashMap<>();
        for (MenuPO po : list) {
            map.put(po.getId(), menuAssembler.toNode(po));
        }
        List<MenuNodeVO> roots = new ArrayList<>();
        for (MenuPO po : list) {
            MenuNodeVO node = map.get(po.getId());
            Long pid = po.getParentId() == null ? 0L : po.getParentId();
            if (pid == 0L) {
                roots.add(node);
            } else {
                MenuNodeVO parent = map.get(pid);
                if (parent != null) {
                    parent.getChildren().add(node);
                } else {
                    roots.add(node);
                }
            }
        }
        return Result.ok(roots);
    }
}
