package com.web3.exchange.spot.market.feign;

import com.web3.exchange.spot.market.dto.BybitKlineResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Map;

@FeignClient(name = "bybitClient", url = "https://api.bybit.com")
public interface BybitClient {

    @GetMapping("/v5/market/kline")
    BybitKlineResponse getKlines(
            @RequestParam("symbol") String symbol,
            @RequestParam("interval") String interval,
            @RequestParam("start") String start,
            @RequestParam("end") String end,
            @RequestParam("limit") int limit
    );

}
