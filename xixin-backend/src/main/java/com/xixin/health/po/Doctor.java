package com.xixin.health.po;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Doctor {
    private Integer docId;
    private String docCode;
    private String realName;
    private String password;
    private Integer sex;
    private Integer deptno;
}
