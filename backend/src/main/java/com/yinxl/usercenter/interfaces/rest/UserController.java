package com.yinxl.usercenter.interfaces.rest;

import com.yinxl.usercenter.application.user.UserService;
import com.yinxl.usercenter.application.user.model.UserView;
import com.yinxl.usercenter.infrastructure.security.SecurityContextUtil;
import com.yinxl.usercenter.interfaces.rest.assembler.UserCommandAssembler;
import com.yinxl.usercenter.interfaces.rest.assembler.UserViewAssembler;
import com.yinxl.usercenter.interfaces.rest.dto.AssignRolesRequest;
import com.yinxl.usercenter.interfaces.rest.dto.CreateUserRequest;
import com.yinxl.usercenter.interfaces.rest.dto.ResetPasswordRequest;
import com.yinxl.usercenter.interfaces.rest.dto.UpdateUserRequest;
import com.yinxl.usercenter.interfaces.rest.vo.UserVO;
import com.yinxl.usercenter.shared.api.PageResult;
import com.yinxl.usercenter.shared.api.Result;
import jakarta.validation.Valid;
import java.util.ArrayList;
import java.util.List;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserService userService;
    private final UserCommandAssembler userCommandAssembler;
    private final UserViewAssembler userViewAssembler;

    public UserController(UserService userService,
                          UserCommandAssembler userCommandAssembler,
                          UserViewAssembler userViewAssembler) {
        this.userService = userService;
        this.userCommandAssembler = userCommandAssembler;
        this.userViewAssembler = userViewAssembler;
    }

    @PreAuthorize("@perm.has('system:user:list')")
    @GetMapping
    public Result<PageResult<UserVO>> page(@RequestParam(value = "pageNo", defaultValue = "1") long pageNo,
                                          @RequestParam(value = "pageSize", defaultValue = "10") long pageSize,
                                          @RequestParam(value = "keyword", required = false) String keyword,
                                          @RequestParam(value = "departmentId", required = false) Long departmentId) {
        PageResult<UserView> page = userService.page(pageNo, pageSize, keyword, departmentId, SecurityContextUtil.currentUser().orElse(null));
        List<UserVO> records = new ArrayList<>();
        for (UserView view : page.getRecords()) {
            records.add(userViewAssembler.toVO(view));
        }
        return Result.ok(new PageResult<>(page.getPageNo(), page.getPageSize(), page.getTotal(), records));
    }

    @PreAuthorize("@perm.has('system:user:list')")
    @GetMapping("/{id}")
    public Result<UserVO> getById(@PathVariable("id") Long id) {
        return Result.ok(userViewAssembler.toVO(userService.getById(id)));
    }

    @PreAuthorize("@perm.has('system:user:add')")
    @PostMapping
    public Result<Long> create(@Valid @RequestBody CreateUserRequest request) {
        return Result.ok(userService.create(userCommandAssembler.toCreateCommand(request)));
    }

    @PreAuthorize("@perm.has('system:user:edit')")
    @PutMapping
    public Result<Void> update(@Valid @RequestBody UpdateUserRequest request) {
        userService.update(userCommandAssembler.toUpdateCommand(request));
        return Result.ok(null);
    }

    @PreAuthorize("@perm.has('system:user:delete')")
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable("id") Long id) {
        userService.delete(id);
        return Result.ok(null);
    }

    @PreAuthorize("@perm.has('system:user:resetPwd')")
    @PostMapping("/reset-password")
    public Result<Void> resetPassword(@Valid @RequestBody ResetPasswordRequest request) {
        userService.resetPassword(userCommandAssembler.toResetPasswordCommand(request));
        return Result.ok(null);
    }

    @PreAuthorize("@perm.has('system:user:assignRole')")
    @PostMapping("/assign-roles")
    public Result<Void> assignRoles(@Valid @RequestBody AssignRolesRequest request) {
        userService.assignRoles(userCommandAssembler.toAssignRolesCommand(request));
        return Result.ok(null);
    }
}

