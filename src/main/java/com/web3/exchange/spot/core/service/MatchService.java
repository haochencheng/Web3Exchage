package com.web3.exchange.spot.core.service;

import com.web3.exchange.common.OrderSideEnum;
import com.web3.exchange.spot.order.mapper.SpotOrderMapper;
import com.web3.exchange.spot.order.model.SpotOrderModel;
import com.web3.exchange.spot.order.service.SpotOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class MatchService {


    @Autowired
    private SpotOrderMapper spotOrderMapper;

    @Transactional
    public void matchOrder(SpotOrderModel spotOrderModel) {


    }

}
