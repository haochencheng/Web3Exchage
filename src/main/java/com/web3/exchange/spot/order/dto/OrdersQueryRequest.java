package com.web3.exchange.spot.order.dto;

import com.web3.exchange.common.OrderStatusEnum;
import com.web3.exchange.common.SymbolEnum;
import lombok.Data;

@Data
public class OrdersQueryRequest {


    private SymbolEnum symbol;       // 可选：交易对过滤
    private OrderStatusEnum status;      // 可选：订单状态 key，查询特定状态

    private Integer page = 1;    // 当前页
    private Integer size = 20;   // 每页大小

}
