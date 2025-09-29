package com.web3.exchange.spot.wallet.mapper;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.web3.exchange.spot.wallet.model.WalletModel;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface WalletMapper extends BaseMapper<WalletModel> {

    @Insert({
            "<script>",
            "INSERT INTO wallet(user_id, symbol, total, available, reserved, updated_at) VALUES",
            "<foreach collection='list' item='item' separator=','>",
            "(#{item.userId}, #{item.symbol}, #{item.total}, #{item.available}, #{item.reserved}, #{item.updatedAt})",
            "</foreach>",
            "</script>"
    })
    int insertBatch(@Param("list") List<WalletModel> list);
}
