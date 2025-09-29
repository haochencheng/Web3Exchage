package com.web3.exchange.spot.order.dto;

import lombok.Data;

import java.util.List;

@Data
public class OrdersQueryResponse<T> {

    private List<T> records;
    private long total;
    private long pages;
    private int current;
    private int size;


}
