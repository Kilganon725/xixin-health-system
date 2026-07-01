package com.xixin.health.controller;

import com.xixin.health.common.ApiResponse;
import com.xixin.health.dto.UserLoginRequest;
import com.xixin.health.dto.UserRegisterRequest;
import com.xixin.health.dto.UserResponse;
import com.xixin.health.service.UsersService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UsersController {
    private final UsersService usersService;

    public UsersController(UsersService usersService) {
        this.usersService = usersService;
    }

    @PostMapping("/login")
    public ApiResponse<UserResponse> login(@Valid @RequestBody UserLoginRequest request) {
        return ApiResponse.success(usersService.login(request));
    }

    @GetMapping("/exists/{userId}")
    public ApiResponse<Boolean> exists(@PathVariable String userId) {
        return ApiResponse.success(usersService.exists(userId));
    }

    @PostMapping("/register")
    public ApiResponse<UserResponse> register(@Valid @RequestBody UserRegisterRequest request) {
        return ApiResponse.success("注册成功", usersService.register(request));
    }

    @GetMapping("/{userId}")
    public ApiResponse<UserResponse> getById(@PathVariable String userId) {
        return ApiResponse.success(usersService.getById(userId));
    }
}
