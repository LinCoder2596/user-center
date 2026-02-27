package com.yinxl.usercenter.infrastructure.persistence.po;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("sys_role_permission_link")
public class RolePermissionLinkPO extends BasePO {
    @TableId
    private Long id;
    private Long roleId;
    private Long permissionId;
}

