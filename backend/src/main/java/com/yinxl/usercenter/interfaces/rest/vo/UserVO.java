package com.yinxl.usercenter.interfaces.rest.vo;

import java.time.LocalDateTime;
import lombok.Data;

@Data
public class UserVO {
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

