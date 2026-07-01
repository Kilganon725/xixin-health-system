package com.xixin.health.po;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CiReport {
    private Integer cirId;
    private Integer ciId;
    private String ciName;
    private Integer orderId;
}
