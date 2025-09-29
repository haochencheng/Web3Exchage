package com.web3.exchange.spot.market.controller;

import com.web3.exchange.common.ApiResult;
import com.web3.exchange.common.SymbolEnum;
import com.web3.exchange.spot.market.dto.MarketDepthResponse;
import com.web3.exchange.spot.market.dto.MarketTickerResponse;
import com.web3.exchange.spot.core.service.MarketService;
import com.web3.exchange.spot.market.service.KlineSyncService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/market")
public class MarketController {

    @Autowired
    private KlineSyncService  klineSyncService;

    @Autowired
    private MarketService marketService;

    @GetMapping("/ticker")
    public ApiResult<MarketTickerResponse> getTicker(@RequestParam SymbolEnum symbol) {
        MarketTickerResponse response = marketService.getTicker(symbol);
        return ApiResult.success(response);
    }

    @GetMapping("/depth")
    public ApiResult<MarketDepthResponse> getDepth(
            @RequestParam SymbolEnum symbol,
            @RequestParam(defaultValue = "50") int limit) {
        MarketDepthResponse response = marketService.getDepth(symbol, limit);
        return ApiResult.success(response);
    }

    @GetMapping("/syncKline")
    public ApiResult<String> syncKline() {
        klineSyncService.syncInterval(SymbolEnum.BTC.name(),"1d" );
        return ApiResult.success("ok");
    }

}
