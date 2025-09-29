package com.web3.exchange;

import org.mybatis.spring.annotation.MapperScan;
import org.mybatis.spring.annotation.MapperScans;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
@MapperScan({
        "com.web3.exchange.spot.core.mapper",
        "com.web3.exchange.user.mapper",
        "com.web3.exchange.spot.market.mapper",
        "com.web3.exchange.spot.order.mapper",
        "com.web3.exchange.spot.wallet.mapper",
})
public class WebExchangeApplication {

    public static void main(String[] args) {
        SpringApplication.run(WebExchangeApplication.class, args);
    }

}
