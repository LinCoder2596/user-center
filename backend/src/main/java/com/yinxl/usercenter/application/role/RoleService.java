package com.yinxl.usercenter.application.role;

import com.yinxl.usercenter.application.role.model.AssignRoleMenusCommand;
import com.yinxl.usercenter.application.role.model.AssignRolePermissionsCommand;
import com.yinxl.usercenter.application.role.model.CreateRoleCommand;
import com.yinxl.usercenter.application.role.model.RoleView;
import com.yinxl.usercenter.application.role.model.UpdateRoleCommand;
import java.util.List;

public interface RoleService {
    Long create(CreateRoleCommand command);
    void update(UpdateRoleCommand command);
    void delete(Long id);
    List<RoleView> listAll();
    void assignPermissions(AssignRolePermissionsCommand command);
    void assignMenus(AssignRoleMenusCommand command);
    List<Long> listPermissionIds(Long roleId);
    List<Long> listMenuIds(Long roleId);
}

