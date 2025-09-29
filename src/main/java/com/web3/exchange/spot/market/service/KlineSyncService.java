package com.web3.exchange.spot.market.service;

import com.web3.exchange.common.SymbolEnum;
import com.web3.exchange.spot.market.dto.BybitKline;
import com.web3.exchange.spot.market.dto.BybitKlineResponse;
import com.web3.exchange.spot.market.feign.BybitClient;
import com.web3.exchange.spot.market.feign.KlineConverter;
import com.web3.exchange.spot.market.mapper.KlineMapper;
import com.web3.exchange.spot.market.model.KlineModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class KlineSyncService {

    @Autowired
    private KlineMapper klineMapper;

    @Autowired
    private BybitClient bybitClient;

    // BTC 上市时间
    private static final long BTC_LAUNCH_TIME = 1505606400000L; // 2017-09-17 00:00:00



    /**
     * 同步多个 interval
     */
    public void syncKlines(String symbol, List<String> intervals) {
        for (String interval : intervals) {
            syncInterval(symbol, interval);
        }
    }

    /**
     * 同步单个 interval
     */
    public void syncInterval(String symbol, String interval) {
        Long latestTime = klineMapper.selectLatestTimestamp(symbol, interval);
        long intervalMs = intervalToMillis(interval);
        long start = (latestTime == null) ? BTC_LAUNCH_TIME : latestTime;
        long now = System.currentTimeMillis();

        // 当前周期未结束，不拉取
        if (latestTime != null && now < latestTime + intervalMs) {
            return;
        }

        long end = now;

        while (start + intervalMs <= end) { // 只拉已经完成的K线
            long batchEnd = Math.min(start + intervalMs * 1000, end);

            BybitKlineResponse resp = bybitClient.getKlines(
                    symbol,
                    interval,
                    String.valueOf(start),
                    String.valueOf(batchEnd),
                    500
            );

            if (resp == null || resp.getResult() == null || resp.getResult().getList() == null
                    || resp.getResult().getList().isEmpty()) {
                break;
            }

            List<KlineModel> list = KlineConverter.convert(resp.getResult().getList()).stream()
                    .map(k -> {
                        KlineModel m = new KlineModel();
                        m.setSymbol(symbol);
                        m.setInterval(interval);
                        m.setOpenPrice(k.getOpenPrice());
                        m.setHighPrice(k.getHighPrice());
                        m.setLowPrice(k.getLowPrice());
                        m.setClosePrice(k.getClosePrice());
                        m.setVolume(k.getVolume());
                        m.setTs(k.getStartTime());
                        m.setCreatedAt(LocalDateTime.now());
                        return m;
                    })
                    .collect(Collectors.toList());

            if (!list.isEmpty()) {
                klineMapper.insertBatchIgnoreDuplicate(list);
                start = list.get(list.size() - 1).getTs() + intervalMs;
            } else {
                break;
            }
        }
    }

    private long intervalToMillis(String interval) {
        switch (interval.toLowerCase()) {
            case "1d": return 24 * 60 * 60 * 1000L;
            case "4h": return 4 * 60 * 60 * 1000L;
            default: throw new IllegalArgumentException("Unsupported interval: " + interval);
        }
    }


}
