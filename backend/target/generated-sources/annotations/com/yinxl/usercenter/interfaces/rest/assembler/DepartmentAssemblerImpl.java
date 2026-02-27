package com.yinxl.usercenter.interfaces.rest.assembler;

import com.yinxl.usercenter.infrastructure.persistence.po.DepartmentPO;
import com.yinxl.usercenter.interfaces.rest.vo.DepartmentTreeNode;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-02-24T23:01:26+0800",
    comments = "version: 1.5.5.Final, compiler: Eclipse JDT (IDE) 3.45.0.v20260128-0750, environment: Java 21.0.9 (Eclipse Adoptium)"
)
@Component
public class DepartmentAssemblerImpl implements DepartmentAssembler {

    @Override
    public DepartmentTreeNode toTreeNode(DepartmentPO po) {
        if ( po == null ) {
            return null;
        }

        DepartmentTreeNode departmentTreeNode = new DepartmentTreeNode();

        departmentTreeNode.setId( po.getId() );
        departmentTreeNode.setLeader( po.getLeader() );
        departmentTreeNode.setName( po.getName() );
        departmentTreeNode.setParentId( po.getParentId() );

        return departmentTreeNode;
    }
}
