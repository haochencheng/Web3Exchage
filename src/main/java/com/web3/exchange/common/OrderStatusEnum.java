package com.web3.exchange.common;

public enum OrderStatusEnum {


        NEW("新订单"),
        PARTIALLY_FILLED("部分成交"),
        FILLED("完全成交"),
        CANCELED("已取消");

        private final String description;

        OrderStatusEnum(String description) {
            this.description = description;
        }

        public String getDescription() {
            return description;
        }


}
