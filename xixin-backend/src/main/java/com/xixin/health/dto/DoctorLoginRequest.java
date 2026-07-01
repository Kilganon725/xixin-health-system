package com.xixin.health.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class DoctorLoginRequest {
    @NotBlank(message = "医生编码不能为空")
    private String docCode;
    @NotBlank(message = "密码不能为空")
    private String password;
}
