package com.yinxl.usercenter.application.role.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.yinxl.usercenter.application.role.RoleService;
import com.yinxl.usercenter.application.role.mapper.RoleViewMapper;
import com.yinxl.usercenter.application.role.model.AssignRoleMenusCommand;
import com.yinxl.usercenter.application.role.model.AssignRolePermissionsCommand;
import com.yinxl.usercenter.application.role.model.CreateRoleCommand;
import com.yinxl.usercenter.application.role.model.RoleView;
import com.yinxl.usercenter.application.role.model.UpdateRoleCommand;
import com.yinxl.usercenter.infrastructure.persistence.mapper.RoleMapper;
import com.yinxl.usercenter.infrastructure.persistence.mapper.RoleMenuLinkMapper;
import com.yinxl.usercenter.infrastructure.persistence.mapper.RolePermissionLinkMapper;
import com.yinxl.usercenter.infrastructure.persistence.po.RoleMenuLinkPO;
import com.yinxl.usercenter.infrastructure.persistence.po.RolePO;
import com.yinxl.usercenter.infrastructure.persistence.po.RolePermissionLinkPO;
import com.yinxl.usercenter.shared.api.ErrorCode;
import com.yinxl.usercenter.shared.exception.BusinessException;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class RoleServiceImpl implements RoleService {
    private final RoleMapper roleMapper;
    private final RolePermissionLinkMapper rolePermissionLinkMapper;
    private final RoleMenuLinkMapper roleMenuLinkMapper;
    private final RoleViewMapper roleViewMapper;

    public RoleServiceImpl(RoleMapper roleMapper,
                           RolePermissionLinkMapper rolePermissionLinkMapper,
                           RoleMenuLinkMapper roleMenuLinkMapper,
                           RoleViewMapper roleViewMapper) {
        this.roleMapper = roleMapper;
        this.rolePermissionLinkMapper = rolePermissionLinkMapper;
        this.roleMenuLinkMapper = roleMenuLinkMapper;
        this.roleViewMapper = roleViewMapper;
    }

    @Override
    @Transactional
    public Long create(CreateRoleCommand command) {
        Long cnt = roleMapper.selectCount(new LambdaQueryWrapper<RolePO>()
                .eq(RolePO::getCode, command.getCode())
                .eq(RolePO::getDeleted, 0));
        if (cnt != null && cnt > 0) {
            throw new BusinessException(ErrorCode.BIZ_ERROR, "角色编码已存在");
        }
        RolePO po = new RolePO();
        po.setName(command.getName());
        po.setCode(command.getCode());
        po.setDeleted(0);
        roleMapper.insert(po);
        return po.getId();
    }

    @Override
    @Transactional
    public void update(UpdateRoleCommand command) {
        RolePO po = roleMapper.selectOne(new LambdaQueryWrapper<RolePO>()
                .eq(RolePO::getId, command.getId())
                .eq(RolePO::getDeleted, 0)
                .last("limit 1"));
        if (po == null) {
            throw new BusinessException(ErrorCode.NOT_FOUND);
        }
        po.setName(command.getName());
        po.setCode(command.getCode());
        roleMapper.updateById(po);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        roleMapper.deleteById(id);
    }

    @Override
    public List<RoleView> listAll() {
        List<RolePO> list = roleMapper.selectList(new LambdaQueryWrapper<RolePO>()
                .eq(RolePO::getDeleted, 0)
                .orderByAsc(RolePO::getId));
        List<RoleView> views = new ArrayList<>();
        for (RolePO po : list) {
            views.add(roleViewMapper.toView(po));
        }
        return views;
    }

    @Override
    @Transactional
    public void assignPermissions(AssignRolePermissionsCommand command) {
        RolePO role = roleMapper.selectOne(new LambdaQueryWrapper<RolePO>()
                .eq(RolePO::getId, command.getRoleId())
                .eq(RolePO::getDeleted, 0)
                .last("limit 1"));
        if (role == null) {
            throw new BusinessException(ErrorCode.NOT_FOUND);
        }
        rolePermissionLinkMapper.delete(new LambdaQueryWrapper<RolePermissionLinkPO>()
                .eq(RolePermissionLinkPO::getRoleId, command.getRoleId())
                .eq(RolePermissionLinkPO::getDeleted, 0));
        for (Long permissionId : command.getPermissionIds()) {
            RolePermissionLinkPO link = new RolePermissionLinkPO();
            link.setRoleId(command.getRoleId());
            link.setPermissionId(permissionId);
            link.setDeleted(0);
            rolePermissionLinkMapper.insert(link);
        }
    }

    @Override
    @Transactional
    public void assignMenus(AssignRoleMenusCommand command) {
        RolePO role = roleMapper.selectOne(new LambdaQueryWrapper<RolePO>()
                .eq(RolePO::getId, command.getRoleId())
                .eq(RolePO::getDeleted, 0)
                .last("limit 1"));
        if (role == null) {
            throw new BusinessException(ErrorCode.NOT_FOUND);
        }
        roleMenuLinkMapper.delete(new LambdaQueryWrapper<RoleMenuLinkPO>()
                .eq(RoleMenuLinkPO::getRoleId, command.getRoleId())
                .eq(RoleMenuLinkPO::getDeleted, 0));
        for (Long menuId : command.getMenuIds()) {
            RoleMenuLinkPO link = new RoleMenuLinkPO();
            link.setRoleId(command.getRoleId());
            link.setMenuId(menuId);
            link.setDeleted(0);
            roleMenuLinkMapper.insert(link);
        }
    }

    @Override
    public List<Long> listPermissionIds(Long roleId) {
        List<RolePermissionLinkPO> links = rolePermissionLinkMapper.selectList(new LambdaQueryWrapper<RolePermissionLinkPO>()
                .eq(RolePermissionLinkPO::getRoleId, roleId)
                .eq(RolePermissionLinkPO::getDeleted, 0));
        List<Long> ids = new ArrayList<>();
        for (RolePermissionLinkPO l : links) {
            ids.add(l.getPermissionId());
        }
        return ids;
    }

    @Override
    public List<Long> listMenuIds(Long roleId) {
        List<RoleMenuLinkPO> links = roleMenuLinkMapper.selectList(new LambdaQueryWrapper<RoleMenuLinkPO>()
                .eq(RoleMenuLinkPO::getRoleId, roleId)
                .eq(RoleMenuLinkPO::getDeleted, 0));
        List<Long> ids = new ArrayList<>();
        for (RoleMenuLinkPO l : links) {
            ids.add(l.getMenuId());
        }
        return ids;
    }
}

