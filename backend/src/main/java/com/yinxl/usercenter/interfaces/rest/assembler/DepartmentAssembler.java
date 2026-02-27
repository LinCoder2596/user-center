package com.yinxl.usercenter.interfaces.rest.assembler;

import com.yinxl.usercenter.infrastructure.persistence.po.DepartmentPO;
import com.yinxl.usercenter.interfaces.rest.vo.DepartmentTreeNode;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface DepartmentAssembler {
    DepartmentTreeNode toTreeNode(DepartmentPO po);
}

