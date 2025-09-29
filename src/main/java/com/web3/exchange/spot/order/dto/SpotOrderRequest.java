package com.web3.exchange.spot.order.dto;

import com.web3.exchange.common.SymbolEnum;
import com.web3.exchange.common.OrderSideEnum;
import com.web3.exchange.common.OrderTypeEnum;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class SpotOrderRequest {

    private SymbolEnum symbol;               // 交易对，如 BTC/USDT
    private OrderSideEnum side;           // BUY / SELL
    private OrderTypeEnum type;           // 限价订单 LIMIT / 市价 MARKET
    private BigDecimal price;      // 下单价格（市价可为空）
    private BigDecimal amount;     // 下单数量

}
