package com.yinxl.usercenter.interfaces.rest;

import com.yinxl.usercenter.application.permission.PermissionService;
import com.yinxl.usercenter.application.permission.model.PermissionView;
import com.yinxl.usercenter.interfaces.rest.assembler.PermissionCommandAssembler;
import com.yinxl.usercenter.interfaces.rest.assembler.PermissionViewAssembler;
import com.yinxl.usercenter.interfaces.rest.dto.CreatePermissionRequest;
import com.yinxl.usercenter.interfaces.rest.dto.UpdatePermissionRequest;
import com.yinxl.usercenter.interfaces.rest.vo.PermissionVO;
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
@RequestMapping("/api/permissions")
public class PermissionController {
    private final PermissionService permissionService;
    private final PermissionCommandAssembler permissionCommandAssembler;
    private final PermissionViewAssembler permissionViewAssembler;

    public PermissionController(PermissionService permissionService,
                                PermissionCommandAssembler permissionCommandAssembler,
                                PermissionViewAssembler permissionViewAssembler) {
        this.permissionService = permissionService;
        this.permissionCommandAssembler = permissionCommandAssembler;
        this.permissionViewAssembler = permissionViewAssembler;
    }

    @PreAuthorize("@perm.has('system:perm:list')")
    @GetMapping
    public Result<List<PermissionVO>> list() {
        List<PermissionView> list = permissionService.listAll();
        List<PermissionVO> vos = new ArrayList<>();
        for (PermissionView view : list) {
            vos.add(permissionViewAssembler.toVO(view));
        }
        return Result.ok(vos);
    }

    @PreAuthorize("@perm.has('system:perm:add')")
    @PostMapping
    public Result<Long> create(@Valid @RequestBody CreatePermissionRequest request) {
        return Result.ok(permissionService.create(permissionCommandAssembler.toCreateCommand(request)));
    }

    @PreAuthorize("@perm.has('system:perm:edit')")
    @PutMapping
    public Result<Void> update(@Valid @RequestBody UpdatePermissionRequest request) {
        permissionService.update(permissionCommandAssembler.toUpdateCommand(request));
        return Result.ok(null);
    }

    @PreAuthorize("@perm.has('system:perm:delete')")
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable("id") Long id) {
        permissionService.delete(id);
        return Result.ok(null);
    }
}

