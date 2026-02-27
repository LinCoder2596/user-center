package com.yinxl.usercenter.infrastructure.persistence.po;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("sys_department")
public class DepartmentPO extends BasePO {
    @TableId
    private Long id;
    private String name;
    private Long parentId;
    private Long leader;
}

