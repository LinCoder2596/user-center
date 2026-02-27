package com.yinxl.usercenter.interfaces.rest.assembler;

import com.yinxl.usercenter.infrastructure.persistence.po.MenuPO;
import com.yinxl.usercenter.interfaces.rest.vo.MenuNodeVO;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface MenuAssembler {
    MenuNodeVO toNode(MenuPO po);
}

