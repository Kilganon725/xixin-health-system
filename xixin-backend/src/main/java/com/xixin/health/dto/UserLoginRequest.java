package com.xixin.health.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class UserLoginRequest {
    @NotBlank(message = "手机号不能为空")
    private String userId;
    @NotBlank(message = "密码不能为空")
    private String password;
}
