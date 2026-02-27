package com.yinxl.usercenter.application.user.model;

import java.util.List;
import lombok.Data;

@Data
public class AssignRolesCommand {
    private Long userId;
    private List<Long> roleIds;
}

