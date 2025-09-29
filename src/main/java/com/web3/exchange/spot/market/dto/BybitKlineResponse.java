package com.web3.exchange.spot.market.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
public class BybitKlineResponse {
    private int retCode;
    private String retMsg;
    private Result result;
    private Object retExtInfo;
    private long time;

    @Data
    public static class Result {
        private String symbol;
        private String category;
        private List<List<String>> list; // 注意：这里 Bybit 返回的是二维数组，里面是 [startTime, open, high, low, close, volume, turnover] }
    }

}