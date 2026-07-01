package com.xixin.health.po;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CheckItem {
    private Integer ciId;
    private String ciName;
    private String ciContent;
    private String meaning;
    private String remarks;
}
