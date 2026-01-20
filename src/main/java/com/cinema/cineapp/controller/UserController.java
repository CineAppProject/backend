package com.cinema.cineapp.controller;

import com.cinema.cineapp.dto.request.user.CreateUserRequest;
import com.cinema.cineapp.dto.request.user.LoginRequest;
import com.cinema.cineapp.dto.request.user.UpdateUserStatusRequest;
import com.cinema.cineapp.dto.response.user.CreateUserResponse;
import com.cinema.cineapp.dto.response.user.LoginResponse;
import com.cinema.cineapp.dto.response.user.UpdateUserStatusResponse;
import com.cinema.cineapp.dto.response.user.UserResponse;
import com.cinema.cineapp.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Users", description = "User management")
@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService){
        this.userService = userService;
    }

    @Operation(summary = "Create a user", description = "Creates a new user")
    @ApiResponse(responseCode = "201", description = "User created")
    @ApiResponse(responseCode = "400", description = "Invalid request")
    @PostMapping("/users")
    public ResponseEntity<CreateUserResponse> createUser(@Valid @RequestBody CreateUserRequest request){
        CreateUserResponse response = userService.createUser(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @Operation(summary = "Get users", description = "Get a complete list of users")
    @ApiResponse(responseCode = "201", description = "User retrieved")
    @ApiResponse(responseCode = "400", description = "Invalid request")
    @GetMapping("/users")
    public ResponseEntity<List<UserResponse>> getAllUsers(){
        List<UserResponse> response = userService.getAllUsers();
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @Operation(summary = "Login user", description = "Authenticate user with email and password")
    @ApiResponse(responseCode = "200", description = "Login successful")
    @ApiResponse(responseCode = "401", description = "Invalid credentials")
    @PostMapping("/users/login")
    public ResponseEntity<LoginResponse> login(
            @Valid @RequestBody LoginRequest request) {

        LoginResponse response = userService.login(request);
        return ResponseEntity.ok(response);
    }


    @Operation(summary = "Update user status", description = "Enable or disable a user")
    @ApiResponse(responseCode = "204", description = "User status updated")
    @ApiResponse(responseCode = "404", description = "User not found")
    @PatchMapping("/users/{userId}/status")
    public ResponseEntity<UpdateUserStatusResponse> updateUserStatus(
            @PathVariable Long userId,
            @Valid @RequestBody UpdateUserStatusRequest request) {

        UpdateUserStatusResponse response = userService.updateUserStatus(userId, request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }



}
