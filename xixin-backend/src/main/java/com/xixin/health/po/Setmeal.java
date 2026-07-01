package com.xixin.health.po;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Setmeal {
    private Integer smId;
    private String name;
    private Integer type;
    private Integer price;
}
