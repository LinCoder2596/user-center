package com.yinxl.usercenter.application.permission;

import com.yinxl.usercenter.application.permission.model.CreatePermissionCommand;
import com.yinxl.usercenter.application.permission.model.PermissionView;
import com.yinxl.usercenter.application.permission.model.UpdatePermissionCommand;
import java.util.List;

public interface PermissionService {
    Long create(CreatePermissionCommand command);
    void update(UpdatePermissionCommand command);
    void delete(Long id);
    List<PermissionView> listAll();
}

