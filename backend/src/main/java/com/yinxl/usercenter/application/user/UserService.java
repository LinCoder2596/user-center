package com.yinxl.usercenter.application.user;

import com.yinxl.usercenter.application.user.model.AssignRolesCommand;
import com.yinxl.usercenter.application.user.model.CreateUserCommand;
import com.yinxl.usercenter.application.user.model.ResetPasswordCommand;
import com.yinxl.usercenter.application.user.model.UpdateUserCommand;
import com.yinxl.usercenter.application.user.model.UserView;
import com.yinxl.usercenter.infrastructure.security.LoginUser;
import com.yinxl.usercenter.shared.api.PageResult;

public interface UserService {
    PageResult<UserView> page(long pageNo, long pageSize, String keyword, Long departmentId, LoginUser currentUser);
    UserView getById(Long id);
    Long create(CreateUserCommand command);
    void update(UpdateUserCommand command);
    void delete(Long id);
    void resetPassword(ResetPasswordCommand command);
    void assignRoles(AssignRolesCommand command);
}
