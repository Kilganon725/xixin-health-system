package com.xixin.health.dto;

import com.xixin.health.po.Hospital;
import com.xixin.health.po.Orders;
import com.xixin.health.po.Setmeal;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderDetailResponse {
    private Orders order;
    private UserResponse user;
    private Hospital hospital;
    private Setmeal setmeal;
}
