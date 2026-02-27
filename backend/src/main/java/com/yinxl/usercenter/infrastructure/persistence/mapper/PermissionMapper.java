package com.yinxl.usercenter.infrastructure.persistence.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.yinxl.usercenter.infrastructure.persistence.po.PermissionPO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface PermissionMapper extends BaseMapper<PermissionPO> {
}

