CREATE TABLE kline (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    symbol VARCHAR(20) NOT NULL,
    interval VARCHAR(10) NOT NULL,     -- K线周期：1m, 5m, 1h, 1d
    open_price DECIMAL(20,8) NOT NULL,
    high_price DECIMAL(20,8) NOT NULL,
    low_price DECIMAL(20,8) NOT NULL,
    close_price DECIMAL(20,8) NOT NULL,
    volume DECIMAL(30,8) NOT NULL,
    ts BIGINT NOT NULL,                -- 时间戳
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    UNIQUE KEY symbol_interval_ts(symbol, interval, ts)
);


CREATE TABLE `spot_order` (
                              `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '订单ID',
                              `user_id` BIGINT NOT NULL COMMENT '用户ID',
                              `symbol` VARCHAR(20) NOT NULL COMMENT '交易对，例如 BTC/USDT',
                              `side` TINYINT NOT NULL COMMENT '买/卖：1-BUY, 2-SELL',
                              `type` TINYINT NOT NULL COMMENT '订单类型：1-LIMIT, 2-MARKET',
                              `price` DECIMAL(20,8) NOT NULL COMMENT '下单价格',
                              `quantity` DECIMAL(20,8) NOT NULL COMMENT '下单数量',
                              `filled_quantity` DECIMAL(20,8) NOT NULL DEFAULT 0 COMMENT '已成交数量',
                              `status` TINYINT NOT NULL COMMENT '订单状态：0-NEW, 1-PARTIALLY_FILLED, 2-FILLED, 3-CANCELED',
                              `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
                              `updated_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
                              PRIMARY KEY (`id`),
                              INDEX `idx_user_id` (`user_id`),
                              INDEX `idx_symbol_status` (`symbol`, `status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='现货交易订单表';


CREATE TABLE `wallet` (
                          `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
                          `user_id` BIGINT NOT NULL COMMENT '用户ID',
                          `symbol` VARCHAR(10) NOT NULL COMMENT '币种，如 BTC, USDT',
                          `total` DECIMAL(30,8) NOT NULL DEFAULT 0 COMMENT '总资产',
                          `available` DECIMAL(30,8) NOT NULL DEFAULT 0 COMMENT '可用余额',
                          `reserved` DECIMAL(30,8) NOT NULL DEFAULT 0 COMMENT '冻结/占用余额',
                          `updated_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '最后更新时间',
                          PRIMARY KEY (`id`),
                          UNIQUE KEY `uniq_user_symbol` (`user_id`, `symbol`),
                          INDEX `idx_user_id` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户钱包表';


CREATE TABLE `user` (
                        `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '用户ID',
                        `user_name` VARCHAR(50) NOT NULL COMMENT '用户名',
                        `password` VARCHAR(255) NOT NULL COMMENT '密码（建议存储加密后的哈希）',
                        `email` VARCHAR(100) DEFAULT NULL COMMENT '邮箱',
                        `phone` VARCHAR(20) DEFAULT NULL COMMENT '手机号',
                        `status` TINYINT NOT NULL DEFAULT 1 COMMENT '用户状态：0-禁用,1-启用',
                        `kyc_status` TINYINT NOT NULL DEFAULT 0 COMMENT 'KYC状态：0-未认证,1-已认证,2-审核中',
                        `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
                        `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
                        PRIMARY KEY (`id`),
                        UNIQUE KEY `uniq_user_name` (`user_name`),
                        UNIQUE KEY `uniq_email` (`email`),
                        UNIQUE KEY `uniq_phone` (`phone`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户表';
