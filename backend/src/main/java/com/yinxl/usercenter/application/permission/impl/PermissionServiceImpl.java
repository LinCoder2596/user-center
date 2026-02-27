package com.yinxl.usercenter.application.permission.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.yinxl.usercenter.application.permission.PermissionService;
import com.yinxl.usercenter.application.permission.mapper.PermissionViewMapper;
import com.yinxl.usercenter.application.permission.model.CreatePermissionCommand;
import com.yinxl.usercenter.application.permission.model.PermissionView;
import com.yinxl.usercenter.application.permission.model.UpdatePermissionCommand;
import com.yinxl.usercenter.infrastructure.persistence.mapper.PermissionMapper;
import com.yinxl.usercenter.infrastructure.persistence.po.PermissionPO;
import com.yinxl.usercenter.shared.api.ErrorCode;
import com.yinxl.usercenter.shared.exception.BusinessException;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PermissionServiceImpl implements PermissionService {
    private final PermissionMapper permissionMapper;
    private final PermissionViewMapper permissionViewMapper;

    public PermissionServiceImpl(PermissionMapper permissionMapper, PermissionViewMapper permissionViewMapper) {
        this.permissionMapper = permissionMapper;
        this.permissionViewMapper = permissionViewMapper;
    }

    @Override
    @Transactional
    public Long create(CreatePermissionCommand command) {
        Long cnt = permissionMapper.selectCount(new LambdaQueryWrapper<PermissionPO>()
                .eq(PermissionPO::getCode, command.getCode())
                .eq(PermissionPO::getDeleted, 0));
        if (cnt != null && cnt > 0) {
            throw new BusinessException(ErrorCode.BIZ_ERROR, "权限编码已存在");
        }
        PermissionPO po = new PermissionPO();
        po.setName(command.getName());
        po.setCode(command.getCode());
        po.setType(command.getType());
        po.setDeleted(0);
        permissionMapper.insert(po);
        return po.getId();
    }

    @Override
    @Transactional
    public void update(UpdatePermissionCommand command) {
        PermissionPO po = permissionMapper.selectOne(new LambdaQueryWrapper<PermissionPO>()
                .eq(PermissionPO::getId, command.getId())
                .eq(PermissionPO::getDeleted, 0)
                .last("limit 1"));
        if (po == null) {
            throw new BusinessException(ErrorCode.NOT_FOUND);
        }
        po.setName(command.getName());
        po.setCode(command.getCode());
        po.setType(command.getType());
        permissionMapper.updateById(po);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        permissionMapper.deleteById(id);
    }

    @Override
    public List<PermissionView> listAll() {
        List<PermissionPO> list = permissionMapper.selectList(new LambdaQueryWrapper<PermissionPO>()
                .eq(PermissionPO::getDeleted, 0)
                .orderByAsc(PermissionPO::getId));
        List<PermissionView> views = new ArrayList<>();
        for (PermissionPO po : list) {
            views.add(permissionViewMapper.toView(po));
        }
        return views;
    }
}

