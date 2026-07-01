package com.xixin.health.service;

import com.xixin.health.dto.UserLoginRequest;
import com.xixin.health.dto.UserRegisterRequest;
import com.xixin.health.dto.UserResponse;

public interface UsersService {
    UserResponse login(UserLoginRequest request);

    boolean exists(String userId);

    UserResponse register(UserRegisterRequest request);

    UserResponse getById(String userId);
}
