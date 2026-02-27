package com.yinxl.usercenter.interfaces.rest;

import com.yinxl.usercenter.shared.api.ErrorCode;
import com.yinxl.usercenter.shared.api.Result;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth/cas")
public class CasController {
    @GetMapping("/info")
    public Result<String> info() {
        return Result.fail(ErrorCode.BIZ_ERROR.getCode(), "CAS 模块尚未启用");
    }
}

