package com.web3.exchange.spot.market.model;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@TableName("kline")
public class KlineModel {

    @TableId(type = IdType.AUTO)
    private Long id;
    private String symbol;
    private String interval;
    private BigDecimal openPrice;
    private BigDecimal highPrice;
    private BigDecimal lowPrice;
    private BigDecimal closePrice;
    private BigDecimal volume;
    private Long ts;
    private LocalDateTime createdAt;

}
