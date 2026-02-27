package com.yinxl.usercenter.application.department.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.yinxl.usercenter.application.department.DepartmentService;
import com.yinxl.usercenter.application.department.model.CreateDepartmentCommand;
import com.yinxl.usercenter.application.department.model.UpdateDepartmentCommand;
import com.yinxl.usercenter.infrastructure.persistence.mapper.DepartmentMapper;
import com.yinxl.usercenter.infrastructure.persistence.po.DepartmentPO;
import com.yinxl.usercenter.shared.api.ErrorCode;
import com.yinxl.usercenter.shared.exception.BusinessException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class DepartmentServiceImpl implements DepartmentService {
    private final DepartmentMapper departmentMapper;

    public DepartmentServiceImpl(DepartmentMapper departmentMapper) {
        this.departmentMapper = departmentMapper;
    }

    @Override
    @Transactional
    public Long create(CreateDepartmentCommand command) {
        DepartmentPO po = new DepartmentPO();
        po.setName(command.getName());
        po.setParentId(command.getParentId() == null ? 0L : command.getParentId());
        po.setLeader(command.getLeader());
        po.setDeleted(0);
        departmentMapper.insert(po);
        return po.getId();
    }

    @Override
    @Transactional
    public void update(UpdateDepartmentCommand command) {
        DepartmentPO exists = departmentMapper.selectOne(new LambdaQueryWrapper<DepartmentPO>()
                .eq(DepartmentPO::getId, command.getId())
                .eq(DepartmentPO::getDeleted, 0)
                .last("limit 1"));
        if (exists == null) {
            throw new BusinessException(ErrorCode.NOT_FOUND);
        }
        exists.setName(command.getName());
        exists.setParentId(command.getParentId() == null ? 0L : command.getParentId());
        exists.setLeader(command.getLeader());
        departmentMapper.updateById(exists);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        departmentMapper.deleteById(id);
    }

    @Override
    public List<DepartmentPO> listAll() {
        return departmentMapper.selectList(new LambdaQueryWrapper<DepartmentPO>()
                .eq(DepartmentPO::getDeleted, 0)
                .orderByAsc(DepartmentPO::getId));
    }

    @Override
    public List<Long> listDescendantIds(Long rootDepartmentId) {
        if (rootDepartmentId == null) {
            return List.of();
        }
        List<DepartmentPO> all = listAll();
        Map<Long, List<Long>> children = new HashMap<>();
        for (DepartmentPO d : all) {
            Long pid = d.getParentId() == null ? 0L : d.getParentId();
            children.computeIfAbsent(pid, k -> new ArrayList<>()).add(d.getId());
        }

        List<Long> result = new ArrayList<>();
        ArrayDeque<Long> q = new ArrayDeque<>();
        q.add(rootDepartmentId);
        while (!q.isEmpty()) {
            Long cur = q.poll();
            result.add(cur);
            List<Long> cs = children.get(cur);
            if (cs != null) {
                q.addAll(cs);
            }
        }
        return result;
    }
}

