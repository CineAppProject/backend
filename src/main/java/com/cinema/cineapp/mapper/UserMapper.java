package com.cinema.cineapp.mapper;

import com.cinema.cineapp.domain.model.User;
import com.cinema.cineapp.dto.request.user.CreateUserRequest;
import com.cinema.cineapp.dto.response.user.CreateUserResponse;
import com.cinema.cineapp.dto.response.user.UpdateUserStatusResponse;
import com.cinema.cineapp.dto.response.user.UserResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface UserMapper {

    @Mapping(target = "isEnable", constant = "true")
    User fromCreateUserRequestToUser(CreateUserRequest request);

    CreateUserResponse fromUserToCreateUserResponse(User user);

    UserResponse fromUserToUserResponse(User user);

    List<UserResponse> fromUserListToUserResponseList(List<User> users);

    UpdateUserStatusResponse fromUserToUpdateUserStatusResponse(User user);
}

