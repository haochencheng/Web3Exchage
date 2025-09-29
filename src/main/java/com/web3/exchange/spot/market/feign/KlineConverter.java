package com.web3.exchange.spot.market.feign;

import com.web3.exchange.spot.market.dto.BybitKline;
import com.web3.exchange.spot.market.dto.BybitKlineResponse;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class KlineConverter {
    public static List<BybitKline> convert(List<List<String>> rawList) {
        List<BybitKline> result = new ArrayList<>();
        for (List<String> item : rawList) {
            BybitKline kline = new BybitKline();
            kline.setStartTime(Long.parseLong(item.get(0)));
            kline.setOpenPrice(new BigDecimal(item.get(1)));
            kline.setHighPrice(new BigDecimal(item.get(2)));
            kline.setLowPrice(new BigDecimal(item.get(3)));
            kline.setClosePrice(new BigDecimal(item.get(4)));
            kline.setVolume(new BigDecimal(item.get(5)));
            kline.setTurnover(new BigDecimal(item.get(6)));
            result.add(kline);
        }
        return result;
    }
}
