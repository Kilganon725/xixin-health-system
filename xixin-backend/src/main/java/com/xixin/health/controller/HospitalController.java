package com.xixin.health.controller;

import com.xixin.health.common.ApiResponse;
import com.xixin.health.po.Hospital;
import com.xixin.health.service.HospitalService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/hospitals")
public class HospitalController {
    private final HospitalService hospitalService;

    public HospitalController(HospitalService hospitalService) {
        this.hospitalService = hospitalService;
    }

    @GetMapping
    public ApiResponse<List<Hospital>> list(@RequestParam(required = false) Integer state) {
        return ApiResponse.success(hospitalService.list(state));
    }

    @GetMapping("/{hpId}")
    public ApiResponse<Hospital> getById(@PathVariable Integer hpId) {
        return ApiResponse.success(hospitalService.getById(hpId));
    }
}
