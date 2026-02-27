package com.yinxl.usercenter.application.menu.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.yinxl.usercenter.application.menu.MenuService;
import com.yinxl.usercenter.application.menu.model.CreateMenuCommand;
import com.yinxl.usercenter.application.menu.model.UpdateMenuCommand;
import com.yinxl.usercenter.infrastructure.persistence.mapper.MenuMapper;
import com.yinxl.usercenter.infrastructure.persistence.po.MenuPO;
import com.yinxl.usercenter.shared.api.ErrorCode;
import com.yinxl.usercenter.shared.exception.BusinessException;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class MenuServiceImpl implements MenuService {
    private final MenuMapper menuMapper;

    public MenuServiceImpl(MenuMapper menuMapper) {
        this.menuMapper = menuMapper;
    }

    @Override
    @Transactional
    public Long create(CreateMenuCommand command) {
        MenuPO po = new MenuPO();
        po.setParentId(command.getParentId() == null ? 0L : command.getParentId());
        po.setName(command.getName());
        po.setPath(command.getPath());
        po.setComponent(command.getComponent());
        po.setIcon(command.getIcon());
        po.setSort(command.getSort() == null ? 0 : command.getSort());
        po.setHidden(command.getHidden() == null ? 0 : command.getHidden());
        po.setType(command.getType());
        po.setPermissionCode(command.getPermissionCode());
        po.setDeleted(0);
        menuMapper.insert(po);
        return po.getId();
    }

    @Override
    @Transactional
    public void update(UpdateMenuCommand command) {
        MenuPO exists = menuMapper.selectOne(new LambdaQueryWrapper<MenuPO>()
                .eq(MenuPO::getId, command.getId())
                .eq(MenuPO::getDeleted, 0)
                .last("limit 1"));
        if (exists == null) {
            throw new BusinessException(ErrorCode.NOT_FOUND);
        }
        exists.setParentId(command.getParentId() == null ? 0L : command.getParentId());
        exists.setName(command.getName());
        exists.setPath(command.getPath());
        exists.setComponent(command.getComponent());
        exists.setIcon(command.getIcon());
        if (command.getSort() != null) {
            exists.setSort(command.getSort());
        }
        if (command.getHidden() != null) {
            exists.setHidden(command.getHidden());
        }
        exists.setType(command.getType());
        exists.setPermissionCode(command.getPermissionCode());
        menuMapper.updateById(exists);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        menuMapper.deleteById(id);
    }

    @Override
    public List<MenuPO> listAll() {
        return menuMapper.selectList(new LambdaQueryWrapper<MenuPO>()
                .eq(MenuPO::getDeleted, 0)
                .orderByAsc(MenuPO::getSort)
                .orderByAsc(MenuPO::getId));
    }

    @Override
    public List<MenuPO> listByUser(Long userId, boolean superAdmin) {
        if (superAdmin) {
            return listAll();
        }
        return menuMapper.selectMenusByUserId(userId);
    }
}

