package com.cinema.cineapp.service.impl;

import com.cinema.cineapp.domain.model.User;
import com.cinema.cineapp.dto.request.user.CreateUserRequest;
import com.cinema.cineapp.dto.request.user.LoginRequest;
import com.cinema.cineapp.dto.request.user.UpdateUserStatusRequest;
import com.cinema.cineapp.dto.response.user.CreateUserResponse;
import com.cinema.cineapp.dto.response.user.LoginResponse;
import com.cinema.cineapp.dto.response.user.UpdateUserStatusResponse;
import com.cinema.cineapp.dto.response.user.UserResponse;
import com.cinema.cineapp.exception.ResourceNotFoundException;
import com.cinema.cineapp.mapper.UserMapper;
import com.cinema.cineapp.repository.UserRepository;
import com.cinema.cineapp.service.UserService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {

    private final UserMapper userMapper;
    private final UserRepository userRepository;

    public UserServiceImpl(UserMapper userMapper, UserRepository userRepository) {
        this.userMapper = userMapper;
        this.userRepository = userRepository;
    }

    @Override
    public CreateUserResponse createUser(CreateUserRequest request) {
        User user = userMapper.fromCreateUserRequestToUser(request);
        User savedUser = userRepository.save(user);
        return userMapper.fromUserToCreateUserResponse(savedUser);
    }

    @Override
    public List<UserResponse> getAllUsers(){
        List<User> userList = userRepository.findAll();
        return userMapper.fromUserListToUserResponseList(userList);
    }

    @Override
    public LoginResponse login(LoginRequest loginRequest){
        Optional<User> optionalUser =
                userRepository.findByEmail(loginRequest.getEmail());

        LoginResponse loginResponse = new LoginResponse();

        if (optionalUser.isEmpty()) {
            loginResponse.setResponse("FAIL");
            return loginResponse;
        }

        User user = optionalUser.get();

        if(Objects.equals(user.getPassword(), loginRequest.getPassword())){
            loginResponse.setResponse("SUCCESS");
            loginResponse.setUserType(user.getUserType());
            loginResponse.setEmail(user.getEmail());
            loginResponse.setName(user.getName());
            loginResponse.setSurname(user.getSurname());
            loginResponse.setUserId(user.getUserId());
            return loginResponse;
        }

        loginResponse.setResponse("FAIL");

        return loginResponse;
    }

    @Override
    @Transactional
    public UpdateUserStatusResponse updateUserStatus(Long userId, UpdateUserStatusRequest request){
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found: " + userId));

        user.setIsEnable(request.getIsEnable());
        return userMapper.fromUserToUpdateUserStatusResponse(user);
    }


}
