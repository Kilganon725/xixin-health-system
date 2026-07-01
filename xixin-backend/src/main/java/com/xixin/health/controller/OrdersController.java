package com.xixin.health.controller;

import com.xixin.health.common.ApiResponse;
import com.xixin.health.dto.OrderCreateRequest;
import com.xixin.health.dto.OrderDetailResponse;
import com.xixin.health.service.OrdersService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrdersController {
    private final OrdersService ordersService;

    public OrdersController(OrdersService ordersService) {
        this.ordersService = ordersService;
    }

    @PostMapping
    public ApiResponse<OrderDetailResponse> create(@Valid @RequestBody OrderCreateRequest request) {
        return ApiResponse.success("预约成功", ordersService.create(request));
    }

    @GetMapping
    public ApiResponse<List<OrderDetailResponse>> list(@RequestParam String userId,
                                                       @RequestParam(required = false) Integer state) {
        return ApiResponse.success(ordersService.listByUser(userId, state));
    }

    @GetMapping("/{orderId}")
    public ApiResponse<OrderDetailResponse> getById(@PathVariable Integer orderId) {
        return ApiResponse.success(ordersService.getById(orderId));
    }

    @DeleteMapping("/{orderId}")
    public ApiResponse<Boolean> cancel(@PathVariable Integer orderId, @RequestParam String userId) {
        ordersService.cancel(orderId, userId);
        return ApiResponse.success("取消成功", true);
    }
}
