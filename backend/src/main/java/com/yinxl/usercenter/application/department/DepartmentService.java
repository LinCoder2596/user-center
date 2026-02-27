package com.yinxl.usercenter.application.department;

import com.yinxl.usercenter.application.department.model.CreateDepartmentCommand;
import com.yinxl.usercenter.application.department.model.UpdateDepartmentCommand;
import com.yinxl.usercenter.infrastructure.persistence.po.DepartmentPO;
import java.util.List;

public interface DepartmentService {
    Long create(CreateDepartmentCommand command);
    void update(UpdateDepartmentCommand command);
    void delete(Long id);
    List<DepartmentPO> listAll();
    List<Long> listDescendantIds(Long rootDepartmentId);
}

