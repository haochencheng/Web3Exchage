package com.web3.exchange.spot.wallet.mapper;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.web3.exchange.spot.wallet.model.WalletModel;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface WalletMapper extends BaseMapper<WalletModel> {
}
