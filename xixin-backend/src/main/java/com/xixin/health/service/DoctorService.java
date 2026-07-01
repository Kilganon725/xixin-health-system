package com.xixin.health.service;

import com.xixin.health.dto.DoctorLoginRequest;
import com.xixin.health.dto.DoctorResponse;
import com.xixin.health.dto.OrderDetailResponse;

import java.util.List;

public interface DoctorService {
    DoctorResponse login(DoctorLoginRequest request);

    List<OrderDetailResponse> listOrders(Integer state, String keyword);
}
