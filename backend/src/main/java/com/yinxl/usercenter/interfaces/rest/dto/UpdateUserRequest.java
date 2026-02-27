package com.yinxl.usercenter.interfaces.rest.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class UpdateUserRequest {
    @NotNull
    private Long id;
    private String nickname;
    private String email;
    private String phone;
    private Integer status;
    private Long departmentId;
}

