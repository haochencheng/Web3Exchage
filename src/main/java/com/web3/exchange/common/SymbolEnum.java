
package com.web3.exchange.common;


public enum SymbolEnum {
    BTC("Bitcoin"), USDT("Usdt");
    private final String description;

    SymbolEnum(String description) { this.description = description; }

    public String getDescription() { return description; }
}