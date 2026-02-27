package com.yinxl.usercenter.interfaces.rest;

import com.yinxl.usercenter.application.role.RoleService;
import com.yinxl.usercenter.application.role.model.RoleView;
import com.yinxl.usercenter.interfaces.rest.assembler.RoleCommandAssembler;
import com.yinxl.usercenter.interfaces.rest.assembler.RoleViewAssembler;
import com.yinxl.usercenter.interfaces.rest.dto.AssignRoleMenusRequest;
import com.yinxl.usercenter.interfaces.rest.dto.AssignRolePermissionsRequest;
import com.yinxl.usercenter.interfaces.rest.dto.CreateRoleRequest;
import com.yinxl.usercenter.interfaces.rest.dto.UpdateRoleRequest;
import com.yinxl.usercenter.interfaces.rest.vo.RoleVO;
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
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/roles")
public class RoleController {
    private final RoleService roleService;
    private final RoleCommandAssembler roleCommandAssembler;
    private final RoleViewAssembler roleViewAssembler;

    public RoleController(RoleService roleService, RoleCommandAssembler roleCommandAssembler, RoleViewAssembler roleViewAssembler) {
        this.roleService = roleService;
        this.roleCommandAssembler = roleCommandAssembler;
        this.roleViewAssembler = roleViewAssembler;
    }

    @PreAuthorize("@perm.has('system:role:list')")
    @GetMapping
    public Result<List<RoleVO>> list() {
        List<RoleView> list = roleService.listAll();
        List<RoleVO> vos = new ArrayList<>();
        for (RoleView view : list) {
            vos.add(roleViewAssembler.toVO(view));
        }
        return Result.ok(vos);
    }

    @PreAuthorize("@perm.has('system:role:add')")
    @PostMapping
    public Result<Long> create(@Valid @RequestBody CreateRoleRequest request) {
        return Result.ok(roleService.create(roleCommandAssembler.toCreateCommand(request)));
    }

    @PreAuthorize("@perm.has('system:role:edit')")
    @PutMapping
    public Result<Void> update(@Valid @RequestBody UpdateRoleRequest request) {
        roleService.update(roleCommandAssembler.toUpdateCommand(request));
        return Result.ok(null);
    }

    @PreAuthorize("@perm.has('system:role:delete')")
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable("id") Long id) {
        roleService.delete(id);
        return Result.ok(null);
    }

    @PreAuthorize("@perm.has('system:role:assignPerm')")
    @PostMapping("/assign-permissions")
    public Result<Void> assignPermissions(@Valid @RequestBody AssignRolePermissionsRequest request) {
        roleService.assignPermissions(roleCommandAssembler.toAssignRolePermissionsCommand(request));
        return Result.ok(null);
    }

    @PreAuthorize("@perm.has('system:role:assignMenu')")
    @PostMapping("/assign-menus")
    public Result<Void> assignMenus(@Valid @RequestBody AssignRoleMenusRequest request) {
        roleService.assignMenus(roleCommandAssembler.toAssignRoleMenusCommand(request));
        return Result.ok(null);
    }

    @PreAuthorize("@perm.has('system:role:list')")
    @GetMapping("/{id}/permission-ids")
    public Result<List<Long>> permissionIds(@PathVariable("id") Long id) {
        return Result.ok(roleService.listPermissionIds(id));
    }

    @PreAuthorize("@perm.has('system:role:list')")
    @GetMapping("/{id}/menu-ids")
    public Result<List<Long>> menuIds(@PathVariable("id") Long id) {
        return Result.ok(roleService.listMenuIds(id));
    }
}

