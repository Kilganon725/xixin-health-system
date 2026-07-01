package com.xixin.health.controller;

import com.xixin.health.common.ApiResponse;
import com.xixin.health.dto.DoctorLoginRequest;
import com.xixin.health.dto.DoctorResponse;
import com.xixin.health.dto.OrderDetailResponse;
import com.xixin.health.service.DoctorService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/doctors")
public class DoctorController {
    private final DoctorService doctorService;

    public DoctorController(DoctorService doctorService) {
        this.doctorService = doctorService;
    }

    @PostMapping("/login")
    public ApiResponse<DoctorResponse> login(@Valid @RequestBody DoctorLoginRequest request) {
        return ApiResponse.success(doctorService.login(request));
    }

    @GetMapping("/orders")
    public ApiResponse<List<OrderDetailResponse>> listOrders(@RequestParam(required = false) Integer state,
                                                             @RequestParam(required = false) String keyword) {
        return ApiResponse.success(doctorService.listOrders(state, keyword));
    }
}
