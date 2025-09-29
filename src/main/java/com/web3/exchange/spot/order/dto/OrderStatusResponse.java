package com.web3.exchange.spot.order.dto;

import com.web3.exchange.common.SymbolEnum;
import com.web3.exchange.common.OrderSideEnum;
import com.web3.exchange.common.OrderStatusEnum;
import com.web3.exchange.common.OrderTypeEnum;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class OrderStatusResponse {

    private Long orderId;
    private String clientOrderId;
    private SymbolEnum symbol;
    private OrderSideEnum side;           // 买/卖
    private OrderTypeEnum type;        // LIMIT / MARKET
    private BigDecimal price;
    private BigDecimal quantity;
    private BigDecimal filledQuantity;
    private OrderStatusEnum status;   // 订单状态中文描述
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
