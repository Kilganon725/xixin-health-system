package com.xixin.health.controller;

import com.xixin.health.common.ApiResponse;
import com.xixin.health.dto.SetmealDetailResponse;
import com.xixin.health.po.Setmeal;
import com.xixin.health.service.SetmealService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/setmeals")
public class SetmealController {
    private final SetmealService setmealService;

    public SetmealController(SetmealService setmealService) {
        this.setmealService = setmealService;
    }

    @GetMapping
    public ApiResponse<List<Setmeal>> list(@RequestParam Integer type) {
        return ApiResponse.success(setmealService.listByType(type));
    }

    @GetMapping("/{smId}")
    public ApiResponse<SetmealDetailResponse> getDetail(@PathVariable Integer smId) {
        return ApiResponse.success(setmealService.getDetail(smId));
    }
}
