package com.yinxl.usercenter.interfaces.rest.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CreateUserRequest {
    @NotBlank
    private String username;
    @NotBlank
    private String password;
    private String nickname;
    private String email;
    private String phone;
    private Integer status;
    private Long departmentId;
}

