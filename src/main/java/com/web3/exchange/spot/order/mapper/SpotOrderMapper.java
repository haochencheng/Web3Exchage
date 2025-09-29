package com.web3.exchange.spot.order.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.web3.exchange.spot.order.model.SpotOrderModel;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface SpotOrderMapper extends BaseMapper<SpotOrderModel> {
}
