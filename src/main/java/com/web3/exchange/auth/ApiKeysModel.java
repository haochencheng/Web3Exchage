package com.web3.exchange.auth;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class ApiKeysModel {

    private Long id;              // 主键ID
    private Long userId;          // 所属用户ID
    private String apiKey;        // 公钥
    private String secretKey;     // 私钥
    private String permissions;   // 权限，例如: READ, TRA
    private LocalDateTime createdAt;

}
