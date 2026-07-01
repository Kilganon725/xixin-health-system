package com.xixin.health.controller;

import com.xixin.health.common.ApiResponse;
import com.xixin.health.service.HealthService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/health")
public class HealthController {
    private final HealthService healthService;

    public HealthController(HealthService healthService) {
        this.healthService = healthService;
    }

    @GetMapping
    public ApiResponse<Map<String, String>> health() {
        return ApiResponse.success("熙心健康体检系统后端运行正常", healthService.health());
    }
}
