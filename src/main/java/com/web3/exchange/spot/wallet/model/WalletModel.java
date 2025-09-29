package com.web3.exchange.spot.wallet.model;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@TableName("wallet")
public class WalletModel {

        @TableId(type = IdType.AUTO)
        private Long id;               // 主键ID
        private Long userId;           // 用户ID
        private String currency;       // 币种，如 BTC, USDT
        private BigDecimal total;      // 总资产
        private BigDecimal available;  // 可用余额
        private BigDecimal reserved;   // 冻结/占用余额
        private LocalDateTime updatedAt; // 最后更新时间


}
