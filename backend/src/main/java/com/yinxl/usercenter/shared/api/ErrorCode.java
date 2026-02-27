package com.yinxl.usercenter.shared.api;

import lombok.Getter;

@Getter
public enum ErrorCode {
    PARAM_INVALID(10001, "参数错误"),
    UNAUTHORIZED(10002, "未登录或登录已过期"),
    FORBIDDEN(10003, "无权限"),
    NOT_FOUND(10004, "资源不存在"),
    BIZ_ERROR(10005, "业务错误"),
    SYSTEM_ERROR(20000, "系统错误");

    private final int code;
    private final String message;

    ErrorCode(int code, String message) {
        this.code = code;
        this.message = message;
    }
}

