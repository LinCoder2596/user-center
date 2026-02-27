package com.yinxl.usercenter.application.user.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.yinxl.usercenter.application.department.DepartmentService;
import com.yinxl.usercenter.application.user.UserService;
import com.yinxl.usercenter.application.user.mapper.UserViewMapper;
import com.yinxl.usercenter.application.user.model.AssignRolesCommand;
import com.yinxl.usercenter.application.user.model.CreateUserCommand;
import com.yinxl.usercenter.application.user.model.ResetPasswordCommand;
import com.yinxl.usercenter.application.user.model.UpdateUserCommand;
import com.yinxl.usercenter.application.user.model.UserView;
import com.yinxl.usercenter.infrastructure.persistence.mapper.UserMapper;
import com.yinxl.usercenter.infrastructure.persistence.mapper.UserRoleLinkMapper;
import com.yinxl.usercenter.infrastructure.persistence.po.UserPO;
import com.yinxl.usercenter.infrastructure.persistence.po.UserRoleLinkPO;
import com.yinxl.usercenter.infrastructure.security.LoginUser;
import com.yinxl.usercenter.shared.api.ErrorCode;
import com.yinxl.usercenter.shared.api.PageResult;
import com.yinxl.usercenter.shared.exception.BusinessException;
import java.util.ArrayList;
import java.util.List;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserServiceImpl implements UserService {
    private final UserMapper userMapper;
    private final UserRoleLinkMapper userRoleLinkMapper;
    private final DepartmentService departmentService;
    private final PasswordEncoder passwordEncoder;
    private final UserViewMapper userViewMapper;

    public UserServiceImpl(UserMapper userMapper,
                           UserRoleLinkMapper userRoleLinkMapper,
                           DepartmentService departmentService,
                           PasswordEncoder passwordEncoder,
                           UserViewMapper userViewMapper) {
        this.userMapper = userMapper;
        this.userRoleLinkMapper = userRoleLinkMapper;
        this.departmentService = departmentService;
        this.passwordEncoder = passwordEncoder;
        this.userViewMapper = userViewMapper;
    }

    @Override
    public PageResult<UserView> page(long pageNo, long pageSize, String keyword, Long departmentId, LoginUser currentUser) {
        LambdaQueryWrapper<UserPO> wrapper = new LambdaQueryWrapper<UserPO>()
                .eq(UserPO::getDeleted, 0)
                .orderByDesc(UserPO::getId);

        if (keyword != null && !keyword.isBlank()) {
            wrapper.and(w -> w.like(UserPO::getUsername, keyword)
                    .or().like(UserPO::getNickname, keyword)
                    .or().like(UserPO::getPhone, keyword));
        }

        if (currentUser != null && !currentUser.isSuperAdmin()) {
            Long curDeptId = currentUser.getDepartmentId();
            List<Long> allowedDeptIds = departmentService.listDescendantIds(curDeptId);
            if (allowedDeptIds.isEmpty()) {
                wrapper.eq(UserPO::getDepartmentId, -1L);
            } else if (departmentId != null) {
                if (!allowedDeptIds.contains(departmentId)) {
                    wrapper.eq(UserPO::getDepartmentId, -1L);
                } else {
                    wrapper.eq(UserPO::getDepartmentId, departmentId);
                }
            } else {
                wrapper.in(UserPO::getDepartmentId, allowedDeptIds);
            }
        } else if (departmentId != null) {
            wrapper.eq(UserPO::getDepartmentId, departmentId);
        }

        Page<UserPO> page = userMapper.selectPage(new Page<>(pageNo, pageSize), wrapper);
        List<UserView> views = new ArrayList<>();
        for (UserPO po : page.getRecords()) {
            views.add(userViewMapper.toView(po));
        }
        return new PageResult<>(pageNo, pageSize, page.getTotal(), views);
    }

    @Override
    public UserView getById(Long id) {
        UserPO user = userMapper.selectOne(new LambdaQueryWrapper<UserPO>()
                .eq(UserPO::getId, id)
                .eq(UserPO::getDeleted, 0)
                .last("limit 1"));
        if (user == null) {
            throw new BusinessException(ErrorCode.NOT_FOUND);
        }
        return userViewMapper.toView(user);
    }

    @Override
    @Transactional
    public Long create(CreateUserCommand command) {
        Long cnt = userMapper.selectCount(new LambdaQueryWrapper<UserPO>()
                .eq(UserPO::getUsername, command.getUsername())
                .eq(UserPO::getDeleted, 0));
        if (cnt != null && cnt > 0) {
            throw new BusinessException(ErrorCode.BIZ_ERROR, "用户名已存在");
        }
        UserPO po = new UserPO();
        po.setUsername(command.getUsername());
        po.setPassword(passwordEncoder.encode(command.getPassword()));
        po.setNickname(command.getNickname());
        po.setEmail(command.getEmail());
        po.setPhone(command.getPhone());
        po.setStatus(command.getStatus() == null ? 1 : command.getStatus());
        po.setDepartmentId(command.getDepartmentId());
        po.setSuperAdmin(0);
        po.setDeleted(0);
        userMapper.insert(po);
        return po.getId();
    }

    @Override
    @Transactional
    public void update(UpdateUserCommand command) {
        UserPO user = userMapper.selectOne(new LambdaQueryWrapper<UserPO>()
                .eq(UserPO::getId, command.getId())
                .eq(UserPO::getDeleted, 0)
                .last("limit 1"));
        if (user == null) {
            throw new BusinessException(ErrorCode.NOT_FOUND);
        }
        if (command.getNickname() != null) {
            user.setNickname(command.getNickname());
        }
        if (command.getEmail() != null) {
            user.setEmail(command.getEmail());
        }
        if (command.getPhone() != null) {
            user.setPhone(command.getPhone());
        }
        if (command.getStatus() != null) {
            user.setStatus(command.getStatus());
        }
        if (command.getDepartmentId() != null) {
            user.setDepartmentId(command.getDepartmentId());
        }
        userMapper.updateById(user);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        userMapper.deleteById(id);
    }

    @Override
    @Transactional
    public void resetPassword(ResetPasswordCommand command) {
        UserPO user = userMapper.selectOne(new LambdaQueryWrapper<UserPO>()
                .eq(UserPO::getId, command.getUserId())
                .eq(UserPO::getDeleted, 0)
                .last("limit 1"));
        if (user == null) {
            throw new BusinessException(ErrorCode.NOT_FOUND);
        }
        user.setPassword(passwordEncoder.encode(command.getNewPassword()));
        userMapper.updateById(user);
    }

    @Override
    @Transactional
    public void assignRoles(AssignRolesCommand command) {
        UserPO user = userMapper.selectOne(new LambdaQueryWrapper<UserPO>()
                .eq(UserPO::getId, command.getUserId())
                .eq(UserPO::getDeleted, 0)
                .last("limit 1"));
        if (user == null) {
            throw new BusinessException(ErrorCode.NOT_FOUND);
        }
        userRoleLinkMapper.delete(new LambdaQueryWrapper<UserRoleLinkPO>()
                .eq(UserRoleLinkPO::getUserId, command.getUserId())
                .eq(UserRoleLinkPO::getDeleted, 0));
        for (Long roleId : command.getRoleIds()) {
            UserRoleLinkPO link = new UserRoleLinkPO();
            link.setUserId(command.getUserId());
            link.setRoleId(roleId);
            link.setDeleted(0);
            userRoleLinkMapper.insert(link);
        }
    }
}

