package com.yinxl.usercenter.interfaces.rest.vo;

import java.util.ArrayList;
import java.util.List;
import lombok.Data;

@Data
public class MenuNodeVO {
    private Long id;
    private Long parentId;
    private String name;
    private String path;
    private String component;
    private String icon;
    private Integer sort;
    private Integer hidden;
    private String type;
    private String permissionCode;
    private List<MenuNodeVO> children = new ArrayList<>();
}

