package com.web3.exchange.user.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class UserDto {

    @NotEmpty
    private String userName;

    @NotEmpty
    private String password;

}
