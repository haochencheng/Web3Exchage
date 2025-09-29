package com.web3.exchange.spot.market.dto;

import com.web3.exchange.common.SymbolEnum;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
public class MarketDepthResponse {

    private SymbolEnum symbol;
    private List<OrderBookEntry> bids; // 买单列表（按价格降序）
    private List<OrderBookEntry> asks; // 卖单列表（按价格升序）
    private long timestamp;

    @Data
    public static class OrderBookEntry {
        private BigDecimal price;
        private BigDecimal quantity;
    }
}
