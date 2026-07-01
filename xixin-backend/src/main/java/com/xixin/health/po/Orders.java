package com.xixin.health.po;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Orders {
    private Integer orderId;
    private LocalDate orderDate;
    private String userId;
    private Integer hpId;
    private Integer smId;
    private Integer state;
}
