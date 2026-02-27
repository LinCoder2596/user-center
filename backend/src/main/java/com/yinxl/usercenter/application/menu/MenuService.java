package com.yinxl.usercenter.application.menu;

import com.yinxl.usercenter.application.menu.model.CreateMenuCommand;
import com.yinxl.usercenter.application.menu.model.UpdateMenuCommand;
import com.yinxl.usercenter.infrastructure.persistence.po.MenuPO;
import java.util.List;

public interface MenuService {
    Long create(CreateMenuCommand command);
    void update(UpdateMenuCommand command);
    void delete(Long id);
    List<MenuPO> listAll();
    List<MenuPO> listByUser(Long userId, boolean superAdmin);
}

