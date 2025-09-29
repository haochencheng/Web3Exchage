
package com.web3.exchange.common;


public enum CurrencyEnum {
    BTC("Bitcoin"), USDT("Usdt");
    private final String description;

    CurrencyEnum(String description) { this.description = description; }

    public String getDescription() { return description; }
}