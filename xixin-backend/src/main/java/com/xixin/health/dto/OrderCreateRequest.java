package com.xixin.health.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;

@Data
public class OrderCreateRequest {
    @NotNull(message = "预约日期不能为空")
    private LocalDate orderDate;
    @NotNull(message = "用户编号不能为空")
    private String userId;
    @NotNull(message = "医院编号不能为空")
    private Integer hpId;
    @NotNull(message = "套餐编号不能为空")
    private Integer smId;
}
