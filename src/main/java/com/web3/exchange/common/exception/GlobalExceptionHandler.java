package com.web3.exchange.common.exception;

import com.web3.exchange.common.ApiResult;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice(basePackages = "com.web3.exchange.**.controller")
@ResponseBody
@Slf4j
public class GlobalExceptionHandler {

    /**
     *
     * 通用异常处理
     */
    @ExceptionHandler(Exception.class)
    public ApiResult<String> exceptionHandler(Exception ex) {
        log.error(ex.getMessage());
        return ApiResult.failure(ResultEnum.FAIL.getKey(),ResultEnum.FAIL.getValue());
    }


}
