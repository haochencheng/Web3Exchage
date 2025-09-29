package com.web3.exchange.common.exception;

import com.web3.exchange.common.BaseEnum;
import lombok.Getter;

@Getter
public enum ResultEnum implements BaseEnum {


    SUCCESS(1, "操作成功！"),

    FAIL(0, "操作失败！");


    private final int key;
    private final String value;

    ResultEnum(int key, String value) {
        this.key = key;
        this.value = value;
    }

    public int getKey() {
        return key;
    }

    public String getValue() {
        return value;
    }

    public static ResultEnum fromKey(int key) {
        for (ResultEnum type : ResultEnum.values()) {
            if (type.key == key) return type;
        }
        throw new IllegalArgumentException("Invalid OrderType key: " + key);
    }

}
