package com.yinxl.usercenter.interfaces.rest;

import com.yinxl.usercenter.application.menu.MenuService;
import com.yinxl.usercenter.infrastructure.persistence.po.MenuPO;
import com.yinxl.usercenter.interfaces.rest.assembler.MenuAssembler;
import com.yinxl.usercenter.interfaces.rest.assembler.MenuCommandAssembler;
import com.yinxl.usercenter.interfaces.rest.dto.CreateMenuRequest;
import com.yinxl.usercenter.interfaces.rest.dto.UpdateMenuRequest;
import com.yinxl.usercenter.interfaces.rest.vo.MenuNodeVO;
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
@RequestMapping("/api/menus")
public class MenuController {
    private final MenuService menuService;
    private final MenuCommandAssembler menuCommandAssembler;
    private final MenuAssembler menuAssembler;

    public MenuController(MenuService menuService, MenuCommandAssembler menuCommandAssembler, MenuAssembler menuAssembler) {
        this.menuService = menuService;
        this.menuCommandAssembler = menuCommandAssembler;
        this.menuAssembler = menuAssembler;
    }

    @PreAuthorize("@perm.has('system:menu:add')")
    @PostMapping
    public Result<Long> create(@Valid @RequestBody CreateMenuRequest request) {
        return Result.ok(menuService.create(menuCommandAssembler.toCreateCommand(request)));
    }

    @PreAuthorize("@perm.has('system:menu:edit')")
    @PutMapping
    public Result<Void> update(@Valid @RequestBody UpdateMenuRequest request) {
        menuService.update(menuCommandAssembler.toUpdateCommand(request));
        return Result.ok(null);
    }

    @PreAuthorize("@perm.has('system:menu:delete')")
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable("id") Long id) {
        menuService.delete(id);
        return Result.ok(null);
    }

    @PreAuthorize("@perm.has('system:menu:list')")
    @GetMapping("/tree")
    public Result<List<MenuNodeVO>> tree() {
        List<MenuPO> list = menuService.listAll();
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

