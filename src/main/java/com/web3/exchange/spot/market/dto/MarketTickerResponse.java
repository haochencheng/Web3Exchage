package com.web3.exchange.spot.market.dto;

import com.web3.exchange.common.SymbolEnum;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class MarketTickerResponse {

    private SymbolEnum symbol;          // 交易对，例如 BTC-USDT
    private BigDecimal lastPrice; // 最新成交价
    private BigDecimal openPrice; // 开盘价（24小时）
    private BigDecimal highPrice; // 最高价（24小时）
    private BigDecimal lowPrice;  // 最低价（24小时）
    private BigDecimal volume;    // 交易量（24小时）
    private LocalDateTime timestamp;

}
