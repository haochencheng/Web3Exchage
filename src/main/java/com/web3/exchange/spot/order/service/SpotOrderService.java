package com.web3.exchange.spot.order.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.web3.exchange.common.OrderSideEnum;
import com.web3.exchange.common.OrderStatusEnum;
import com.web3.exchange.common.OrderTypeEnum;
import com.web3.exchange.spot.order.dto.*;
import com.web3.exchange.spot.order.mapper.SpotOrderMapper;
import com.web3.exchange.spot.order.model.SpotOrderModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class SpotOrderService {

    @Autowired
    private SpotOrderMapper spotOrderMapper;


    @Transactional
    public Long placeOrder(Long userId, SpotOrderRequest request) {
        // 构建订单实体
        SpotOrderModel order = new SpotOrderModel();
        order.setUserId(userId);
        order.setSymbol(request.getSymbol());
        order.setSide(request.getSide()); // 可以改为 OrderSide 枚举
        order.setPrice(request.getPrice() != null ? request.getPrice() : BigDecimal.ZERO);
        order.setQuantity(request.getAmount());
        order.setFilledQuantity(BigDecimal.ZERO);
        order.setStatus(OrderStatusEnum.NEW); // 初始状态
        order.setCreatedAt(LocalDateTime.now());
        order.setUpdatedAt(LocalDateTime.now());
        spotOrderMapper.insert(order); // 插入数据库，id 会回填
        // 2. 冻结用户资产
//        walletService.freezeAssets(userId, order.getSide(), order.getPrice(), order.getQuantity());

        // 3. 撮合
//        matchOrder(order);


        return order.getId();
    }


    @Transactional
    public boolean cancelOrder(Long userId, CancelOrderRequest request) {
        SpotOrderModel order ;
        // 通过 orderId 查询
        if (request.getOrderId() != null) {
            order = spotOrderMapper.selectById(request.getOrderId());
        } else {
            throw new IllegalArgumentException("orderId 或 clientOrderId 必须提供");
        }
        if (order == null) {
            throw new IllegalArgumentException("订单不存在");
        }
        // 只有 NEW 或 PARTIALLY_FILLED 的订单可以撤单
        if (!order.getStatus().equals(OrderStatusEnum.PARTIALLY_FILLED)){
            throw new IllegalStateException("订单不可撤销");
        }
        // 更新订单状态为 CANCELED
        order.setStatus(OrderStatusEnum.CANCELED);
        order.setUpdatedAt(LocalDateTime.now());
        int updated = spotOrderMapper.updateById(order);
        return updated > 0;
    }

    public OrderStatusResponse getOrderStatus(Long userId, Long orderId) {
        SpotOrderModel order = spotOrderMapper.selectById(orderId);

        if (order == null || !order.getUserId().equals(userId)) {
            throw new IllegalArgumentException("订单不存在或无权限查看");
        }

        OrderStatusResponse response = new OrderStatusResponse();
        response.setOrderId(order.getId());
        response.setSymbol(order.getSymbol());
        response.setSide(order.getSide());
        response.setType(order.getType());
        response.setPrice(order.getPrice());
        response.setQuantity(order.getQuantity());
        response.setFilledQuantity(order.getFilledQuantity());
        response.setStatus(order.getStatus());
        response.setCreatedAt(order.getCreatedAt());
        response.setUpdatedAt(order.getUpdatedAt());

        return response;
    }

    public OrdersQueryResponse<OrderStatusResponse> listOrders(Long userId, OrdersQueryRequest request) {
        Page<SpotOrderModel> page = new Page<>(request.getPage(), request.getSize());

        LambdaQueryWrapper<SpotOrderModel> query = new LambdaQueryWrapper<>();
        query.eq(SpotOrderModel::getUserId, userId);
        if (request.getSymbol() != null) {
            query.eq(SpotOrderModel::getSymbol, request.getSymbol());
        }
        if (request.getStatus() != null) {
            query.eq(SpotOrderModel::getStatus, request.getStatus());
        }

        query.orderByDesc(SpotOrderModel::getCreatedAt);

        Page<SpotOrderModel> ordersPage = spotOrderMapper.selectPage(page, query);

        OrdersQueryResponse<OrderStatusResponse> response = new OrdersQueryResponse<>();
        List<OrderStatusResponse> records = ordersPage.getRecords().stream().map(order -> {
            OrderStatusResponse resp = new OrderStatusResponse();
            resp.setOrderId(order.getId());
            resp.setSymbol(order.getSymbol());
            resp.setSide(order.getSide());
            resp.setType(order.getType());
            resp.setPrice(order.getPrice());
            resp.setQuantity(order.getQuantity());
            resp.setFilledQuantity(order.getFilledQuantity());
            resp.setStatus(order.getStatus());
            resp.setCreatedAt(order.getCreatedAt());
            resp.setUpdatedAt(order.getUpdatedAt());
            return resp;
        }).toList();

        response.setRecords(records);
        response.setTotal(ordersPage.getTotal());
        response.setPages(ordersPage.getPages());
        response.setCurrent((int) ordersPage.getCurrent());
        response.setSize((int) ordersPage.getSize());

        return response;
    }


}
