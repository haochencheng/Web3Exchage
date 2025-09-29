package com.web3.exchange.common;

public enum OrderTypeEnum implements BaseEnum{

    LIMIT(1, "限价订单"),
    MARKET(2, "市价订单");

    private final int key;
    private final String value;

    OrderTypeEnum(int key, String value) {
        this.key = key;
        this.value = value;
    }

    public int getKey() {
        return key;
    }

    public String getValue() {
        return value;
    }

    public static OrderTypeEnum fromKey(int key) {
        for (OrderTypeEnum type : OrderTypeEnum.values()) {
            if (type.key == key) return type;
        }
        throw new IllegalArgumentException("Invalid OrderType key: " + key);
    }
}