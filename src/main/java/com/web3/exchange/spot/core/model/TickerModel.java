package com.web3.exchange.spot.core.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@TableName("ticker")
public class TickerModel {

    @TableId(type = IdType.AUTO)
    private Long id;              // 主键
    private String symbol;        // 交易对，例如 BTC-USDT
    private BigDecimal lastPrice; // 最新成交价
    private BigDecimal openPrice; // 开盘价（24小时）
    private BigDecimal highPrice; // 最高价（24小时）
    private BigDecimal lowPrice;  // 最低价（24小时）
    private BigDecimal volume;    // 成交量（24小时）
    private BigDecimal turnover;  // 成交额（24小时）
    private LocalDateTime ts;     // 数据计算时间戳
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;


}
