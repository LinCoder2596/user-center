package com.yinxl.usercenter.interfaces.rest.vo;

import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CurrentUserResponse {
    private Long id;
    private String username;
    private String nickname;
    private Long departmentId;
    private boolean superAdmin;
    private List<String> roles;
    private List<String> permissions;
}

