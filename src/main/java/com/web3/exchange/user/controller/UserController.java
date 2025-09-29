package com.web3.exchange.user.controller;

import com.web3.exchange.common.ApiResult;
import com.web3.exchange.user.dto.UserDto;
import com.web3.exchange.user.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller("/api/v1/user")
public class UserController {

    @Autowired
    private UserService userService;

    @RequestMapping("/register")
    public ApiResult register(UserDto userDto) {
        userService.createUser(userDto);
        return ApiResult.success();
    }


}
