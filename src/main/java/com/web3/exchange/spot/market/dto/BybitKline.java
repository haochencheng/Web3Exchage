package com.web3.exchange.spot.market.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class BybitKline {

    /**
     * 开始时间 (毫秒时间戳)
     */
    private Long startTime;
    /**
     * 开盘价
     */
    private BigDecimal openPrice;
    /**
     * 最高价
     */
    private BigDecimal highPrice;
    /**
     * 最低价
     */
    private BigDecimal lowPrice;
    /**
     * 收盘价
     */
    private BigDecimal closePrice;
    /**
     * 成交量 * USDT/USDC 合约：单位是 base coin (例如 BTC) * Inverse 合约：单位是 quote coin (例如 USD)
     */
    private BigDecimal volume;
    /**
     * 成交额 * USDT/USDC 合约：单位是 quote coin (例如 USDT) * Inverse 合约：单位是 base coin (例如 BTC)
     */
    private BigDecimal turnover;

}
