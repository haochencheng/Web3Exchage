package com.web3.exchange.spot.order.controller;

import com.web3.exchange.common.ApiResult;
import com.web3.exchange.spot.order.dto.*;
import com.web3.exchange.spot.order.service.SpotOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/spot/order")
public class SpotOrderController {

    @Autowired
    private SpotOrderService spotOrderService;

        @PostMapping
        public ApiResult<Long> placeOrder(@RequestBody SpotOrderRequest request,@RequestHeader Long userId) {
            // userId 可以从 token/session 获取，这里简化用 Header
            Long orderId = spotOrderService.placeOrder(userId,request);
            return ApiResult.success(orderId);
        }

    @PostMapping("/cancel")
    public ApiResult<?> cancelOrder(@RequestBody CancelOrderRequest request,
                                         @RequestHeader("userId") Long userId) {
        spotOrderService.cancelOrder(userId, request);
        return ApiResult.success("Order canceled successfully");
    }

    @GetMapping("/{id}")
    public ApiResult<OrderStatusResponse> getOrderStatus(@PathVariable("id") Long orderId,
                                                              @RequestHeader("userId") Long userId) {
        OrderStatusResponse response = spotOrderService.getOrderStatus(userId, orderId);
        return ApiResult.success(response);
    }

    @GetMapping("/list")
    public ApiResult<OrdersQueryResponse<OrderStatusResponse>> listOrders(
            OrdersQueryRequest request,
            @RequestHeader("userId") Long userId) {
        OrdersQueryResponse<OrderStatusResponse> response = spotOrderService.listOrders(userId, request);
        return ApiResult.success(response);
    }

}
