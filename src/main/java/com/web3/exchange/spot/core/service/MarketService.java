package com.web3.exchange.spot.core.service;

import com.web3.exchange.common.OrderSideEnum;
import com.web3.exchange.common.SymbolEnum;
import com.web3.exchange.spot.market.dto.MarketDepthResponse;
import com.web3.exchange.spot.market.dto.MarketTickerResponse;
import com.web3.exchange.spot.core.mapper.TickerMapper;
import com.web3.exchange.spot.core.model.TickerModel;
import com.web3.exchange.spot.order.mapper.SpotOrderMapper;
import com.web3.exchange.spot.order.model.SpotOrderModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class MarketService {

    @Autowired
    private SpotOrderMapper spotOrderMapper;

    @Autowired
    private TickerMapper tickerMapper;

    // 定时任务离线计算通过队列实时累加

    public MarketTickerResponse getTicker(SymbolEnum symbol) {
        MarketTickerResponse ticker = new MarketTickerResponse();
        ticker.setSymbol(symbol);

        // 查询最近24小时的成交数据
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime dayAgo = now.minusHours(24);

        TickerModel tickerModel = tickerMapper.selectByDay(symbol.name(), dayAgo);

        ticker.setOpenPrice(tickerModel.getOpenPrice());
        ticker.setLastPrice(tickerModel.getLastPrice());
        ticker.setHighPrice(tickerModel.getHighPrice());
        ticker.setLowPrice(tickerModel.getLowPrice());
        ticker.setVolume(tickerModel.getVolume());
        ticker.setTimestamp(now);

        return ticker;
    }


    public MarketDepthResponse getDepth(SymbolEnum symbol, int limit) {
        // 查询买单（BID）：状态为 NEW 或 PARTIALLY_FILLED，按价格 DESC 排序
        List<SpotOrderModel> buyOrders = spotOrderMapper.selectOrderBook(symbol, OrderSideEnum.BUY, limit);
        List<MarketDepthResponse.OrderBookEntry> bids = buyOrders.stream().map(order -> {
            MarketDepthResponse.OrderBookEntry entry = new MarketDepthResponse.OrderBookEntry();
            entry.setPrice(order.getPrice());
            entry.setQuantity(order.getQuantity().subtract(order.getFilledQuantity())); // 剩余可成交量
            return entry;
        }).collect(Collectors.toList());

        // 查询卖单（ASK）：状态为 NEW 或 PARTIALLY_FILLED，按价格 ASC 排序
        List<SpotOrderModel> sellOrders = spotOrderMapper.selectOrderBook(symbol, OrderSideEnum.SELL, limit);
        List<MarketDepthResponse.OrderBookEntry> asks = sellOrders.stream().map(order -> {
            MarketDepthResponse.OrderBookEntry entry = new MarketDepthResponse.OrderBookEntry();
            entry.setPrice(order.getPrice());
            entry.setQuantity(order.getQuantity().subtract(order.getFilledQuantity()));
            return entry;
        }).collect(Collectors.toList());

        MarketDepthResponse response = new MarketDepthResponse();
        response.setSymbol(symbol);
        response.setBids(bids);
        response.setAsks(asks);
        response.setTimestamp(Instant.now().toEpochMilli());

        return response;
    }


}
