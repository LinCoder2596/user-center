package com.yinxl.usercenter.infrastructure.persistence.po;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("sys_permission")
public class PermissionPO extends BasePO {
    @TableId
    private Long id;
    private String name;
    private String code;
    private String type;
}

