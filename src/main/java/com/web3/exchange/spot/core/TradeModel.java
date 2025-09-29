package com.web3.exchange.spot.core;


import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@TableName("trade")
public class TradeModel {

    private Long id;               // 成交记录ID
    private Long orderId;          // 对应订单ID
    private Long userId;           // 用户ID
    private Long counterpartyId;   // 对手方用户ID
    private String symbol;         // 交易对，例如 BTC/USDT
    private String side;           // 买/卖方向 BUY/SELL
    private BigDecimal price;      // 成交价格
    private BigDecimal quantity;   // 成交数量
    private BigDecimal fee;        // 手续费
    private LocalDateTime createdAt; // 成交时间
}
