package com.web3.exchange.common;

public enum OrderStatusEnum  implements BaseEnum{


        NEW(1, "新订单"),
        PARTIALLY_FILLED(2, "部分成交"),
        FILLED(3, "完全成交"),
        CANCELED(4, "已取消");

        private final int key;
        private final String value;

        OrderStatusEnum(int key, String value) {
                this.key = key;
                this.value = value;
        }

        public int getKey() { return key; }
        public String getValue() { return value; }

        public static OrderStatusEnum fromKey(int key) {
                for (OrderStatusEnum status : OrderStatusEnum.values()) {
                        if (status.key == key) return status;
                }
                throw new IllegalArgumentException("Invalid OrderStatus key: " + key);
        }


}
