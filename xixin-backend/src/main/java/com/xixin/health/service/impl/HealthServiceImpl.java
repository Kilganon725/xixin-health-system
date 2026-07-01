package com.xixin.health.service.impl;

import com.xixin.health.mapper.HealthMapper;
import com.xixin.health.service.HealthService;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class HealthServiceImpl implements HealthService {
    private final HealthMapper healthMapper;

    public HealthServiceImpl(HealthMapper healthMapper) {
        this.healthMapper = healthMapper;
    }

    @Override
    public Map<String, String> health() {
        healthMapper.ping();
        return Map.of("application", "xixin-backend", "database", "tijian");
    }
}
