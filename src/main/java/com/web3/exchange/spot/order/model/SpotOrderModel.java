package com.web3.exchange.spot.order.model;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.web3.exchange.common.OrderTypeEnum;
import com.web3.exchange.common.SymbolEnum;
import com.web3.exchange.common.OrderSideEnum;
import com.web3.exchange.common.OrderStatusEnum;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@TableName("spot_order")
public class SpotOrderModel {

    @TableId(type = IdType.AUTO)
    private Long id;                 // 订单ID
    private Long userId;             // 用户ID
    // CurrencyEnum
    private SymbolEnum symbol;           // 交易对，例如 BTC/USDT

    private OrderSideEnum side;       // LIMIT / MARKET

    // OrderSideEnum
    private OrderTypeEnum type;             // 买/卖：BUY / SELL

    private BigDecimal price;        // 下单价格
    private BigDecimal quantity;     // 下单数量
    private BigDecimal filledQuantity; // 已成交数量
    // OrderStatusEnum
    private OrderStatusEnum status;           // 订单状态：NEW, PARTIALLY_FILLED, FILLED, CANCELED
    private LocalDateTime createdAt; // 创建时间
    private LocalDateTime updatedAt; // 更新时间

}

