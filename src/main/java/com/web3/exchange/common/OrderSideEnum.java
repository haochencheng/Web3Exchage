package com.web3.exchange.common;

public enum OrderSideEnum {

    BUY("买入"),
    SELL("卖出");

    private final String description;

    OrderSideEnum(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }



}
