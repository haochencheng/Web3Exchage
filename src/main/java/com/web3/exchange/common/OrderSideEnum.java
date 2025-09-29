package com.web3.exchange.common;

public enum OrderSideEnum implements BaseEnum{

    BUY(1, "买入"),
    SELL(2, "卖出");

    private final int key;
    private final String value;

    OrderSideEnum(int key, String value) {
        this.key = key;
        this.value = value;
    }

    public int getKey() {
        return key;
    }

    public String getValue() {
        return value;
    }

    // 根据 key 获取枚举
    public static OrderSideEnum fromKey(int key) {
        for (OrderSideEnum side : OrderSideEnum.values()) {
            if (side.key == key) return side;
        }
        throw new IllegalArgumentException("Invalid OrderSide key: " + key);
    }



}
