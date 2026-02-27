package com.yinxl.usercenter.application.user.model;

import java.time.LocalDateTime;
import lombok.Data;

@Data
public class UserView {
    private Long id;
    private String username;
    private String nickname;
    private String email;
    private String phone;
    private Integer status;
    private Long departmentId;
    private Integer superAdmin;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}

