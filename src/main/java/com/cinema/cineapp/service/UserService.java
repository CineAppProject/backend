package com.cinema.cineapp.service;

import com.cinema.cineapp.dto.request.user.CreateUserRequest;
import com.cinema.cineapp.dto.request.user.LoginRequest;
import com.cinema.cineapp.dto.request.user.UpdateUserStatusRequest;
import com.cinema.cineapp.dto.response.user.CreateUserResponse;
import com.cinema.cineapp.dto.response.user.LoginResponse;
import com.cinema.cineapp.dto.response.user.UpdateUserStatusResponse;
import com.cinema.cineapp.dto.response.user.UserResponse;

import java.util.List;

public interface UserService {
    CreateUserResponse createUser(CreateUserRequest request);
    List<UserResponse> getAllUsers();
    LoginResponse login(LoginRequest loginRequest);
    UpdateUserStatusResponse updateUserStatus(Long userId, UpdateUserStatusRequest request);
}
