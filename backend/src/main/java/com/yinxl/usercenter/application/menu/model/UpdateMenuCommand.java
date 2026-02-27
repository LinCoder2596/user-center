package com.yinxl.usercenter.application.menu.model;

import lombok.Data;

@Data
public class UpdateMenuCommand {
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
}

