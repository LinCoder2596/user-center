package com.yinxl.usercenter.interfaces.rest.vo;

import java.util.ArrayList;
import java.util.List;
import lombok.Data;

@Data
public class DepartmentTreeNode {
    private Long id;
    private String name;
    private Long parentId;
    private Long leader;
    private List<DepartmentTreeNode> children = new ArrayList<>();
}

