package com.yinxl.usercenter.application.role.model;

import java.util.List;
import lombok.Data;

@Data
public class AssignRoleMenusCommand {
    private Long roleId;
    private List<Long> menuIds;
}

