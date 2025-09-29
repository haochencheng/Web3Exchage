package com.web3.exchange.user.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("user")
public class UserModel {

    @TableId(type = IdType.AUTO)
    private Long id;

    private String userName;

    private String password;

    private String email;

    private String phone;

    private Integer status;;

    private Integer kyc_status;

    private LocalDateTime createTime;

    private LocalDateTime updateTime;


}
