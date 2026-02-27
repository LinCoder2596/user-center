package com.yinxl.usercenter.interfaces.rest;

import com.yinxl.usercenter.application.department.DepartmentService;
import com.yinxl.usercenter.infrastructure.persistence.po.DepartmentPO;
import com.yinxl.usercenter.interfaces.rest.assembler.DepartmentAssembler;
import com.yinxl.usercenter.interfaces.rest.assembler.DepartmentCommandAssembler;
import com.yinxl.usercenter.interfaces.rest.dto.CreateDepartmentRequest;
import com.yinxl.usercenter.interfaces.rest.dto.UpdateDepartmentRequest;
import com.yinxl.usercenter.interfaces.rest.vo.DepartmentTreeNode;
import com.yinxl.usercenter.shared.api.Result;
import jakarta.validation.Valid;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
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
@RequestMapping("/api/departments")
public class DepartmentController {
    private final DepartmentService departmentService;
    private final DepartmentAssembler departmentAssembler;
    private final DepartmentCommandAssembler departmentCommandAssembler;

    public DepartmentController(DepartmentService departmentService,
                                DepartmentAssembler departmentAssembler,
                                DepartmentCommandAssembler departmentCommandAssembler) {
        this.departmentService = departmentService;
        this.departmentAssembler = departmentAssembler;
        this.departmentCommandAssembler = departmentCommandAssembler;
    }

    @PreAuthorize("@perm.has('system:dept:add')")
    @PostMapping
    public Result<Long> create(@Valid @RequestBody CreateDepartmentRequest request) {
        return Result.ok(departmentService.create(departmentCommandAssembler.toCreateCommand(request)));
    }

    @PreAuthorize("@perm.has('system:dept:edit')")
    @PutMapping
    public Result<Void> update(@Valid @RequestBody UpdateDepartmentRequest request) {
        departmentService.update(departmentCommandAssembler.toUpdateCommand(request));
        return Result.ok(null);
    }

    @PreAuthorize("@perm.has('system:dept:delete')")
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable("id") Long id) {
        departmentService.delete(id);
        return Result.ok(null);
    }

    @PreAuthorize("@perm.has('system:dept:list')")
    @GetMapping("/tree")
    public Result<List<DepartmentTreeNode>> tree() {
        List<DepartmentPO> list = departmentService.listAll();
        Map<Long, DepartmentTreeNode> map = new HashMap<>();
        for (DepartmentPO po : list) {
            map.put(po.getId(), departmentAssembler.toTreeNode(po));
        }
        List<DepartmentTreeNode> roots = new ArrayList<>();
        for (DepartmentPO po : list) {
            DepartmentTreeNode node = map.get(po.getId());
            Long pid = po.getParentId() == null ? 0L : po.getParentId();
            if (pid == 0L) {
                roots.add(node);
            } else {
                DepartmentTreeNode parent = map.get(pid);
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

