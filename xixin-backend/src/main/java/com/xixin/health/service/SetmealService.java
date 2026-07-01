package com.xixin.health.service;

import com.xixin.health.dto.SetmealDetailResponse;
import com.xixin.health.po.Setmeal;

import java.util.List;

public interface SetmealService {
    List<Setmeal> listByType(Integer type);

    SetmealDetailResponse getDetail(Integer smId);
}
