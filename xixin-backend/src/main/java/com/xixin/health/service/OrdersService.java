package com.xixin.health.service;

import com.xixin.health.dto.OrderCreateRequest;
import com.xixin.health.dto.OrderDetailResponse;

import java.util.List;

public interface OrdersService {
    OrderDetailResponse create(OrderCreateRequest request);

    List<OrderDetailResponse> listByUser(String userId, Integer state);

    List<OrderDetailResponse> listForDoctor(Integer state, String keyword);

    OrderDetailResponse getById(Integer orderId);

    void cancel(Integer orderId, String userId);
}
