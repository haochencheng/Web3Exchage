package com.web3.exchange.spot.core.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.web3.exchange.spot.core.model.TickerModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.time.LocalDateTime;

@Mapper
public interface TickerMapper extends BaseMapper<TickerModel> {

    TickerModel selectByDay(@Param("symbol") String symbol,@Param("dayAgo") LocalDateTime dayAgo);
}
