package com.web3.exchange.spot.market.scheduler;

import com.web3.exchange.spot.market.service.KlineSyncService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;

@Component
public class KlineScheduler {

    @Autowired
    private  KlineSyncService klineSyncService;


    // 每天凌晨同步 1day K线
    @Scheduled(cron = "0 5 0 * * ?")
    public void syncDailyKline() {
        klineSyncService.syncKlines("BTCUSDT", List.of("1day"));
    }

    // 每 4 小时同步 4h K线
    @Scheduled(cron = "0 5 0/4 * * ?")
    public void sync4hKline() {
        klineSyncService.syncKlines("BTCUSDT", List.of("4h"));
    }



}
