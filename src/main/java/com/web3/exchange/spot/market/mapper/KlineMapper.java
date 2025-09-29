package com.web3.exchange.spot.market.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.web3.exchange.spot.market.model.KlineModel;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface KlineMapper extends BaseMapper<KlineModel> {
    // 查询最新时间戳
    @Select("SELECT ts FROM kline " +
            "WHERE symbol = #{symbol} AND `interval` = #{interval} " +
            "ORDER BY ts DESC LIMIT 1")
    Long selectLatestTimestamp(@Param("symbol") String symbol,
                               @Param("interval") String interval);

    // 批量插入，忽略重复
    @Insert({
            "<script>",
            "INSERT IGNORE INTO kline(",
            "symbol, `interval`, open_price, high_price, low_price, close_price, volume, ts, created_at",
            ") VALUES ",
            "<foreach collection='list' item='item' separator=','>",
            "(#{item.symbol}, #{item.interval}, #{item.openPrice}, #{item.highPrice}, #{item.lowPrice}, " +
                    "#{item.closePrice}, #{item.volume}, #{item.ts}, #{item.createdAt})",
            "</foreach>",
            "</script>"
    })
    int insertBatchIgnoreDuplicate(@Param("list") List<KlineModel> list);

}
