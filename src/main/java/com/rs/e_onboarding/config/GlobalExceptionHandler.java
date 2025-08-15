package com.rs.e_onboarding.config;

import com.rs.e_onboarding.entity.Result;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(Exception.class)
    public Result handlerException(Exception e) {
        e.printStackTrace();
        //判断是否有异常有异常返回异常没有返回操作失败
        return Result.error(
                StringUtils.hasLength(e.getMessage()) ? e.getMessage() : "操作失败");
    }

}
