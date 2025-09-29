package com.web3.exchange.spot.order.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.web3.exchange.common.OrderSideEnum;
import com.web3.exchange.common.SymbolEnum;
import com.web3.exchange.spot.order.model.SpotOrderModel;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface SpotOrderMapper extends BaseMapper<SpotOrderModel> {


    List<SpotOrderModel> selectOrderBook(SymbolEnum symbol, OrderSideEnum side, Integer limit);
}
