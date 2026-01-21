package com.toyza.service.interfaces;

import com.toyza.dto.Request.UserCreateRequest;
import com.toyza.dto.Response.UserResponse;

import java.util.List;
import java.util.UUID;

public interface UserService {

    UserResponse createUser(UserCreateRequest request);

    UserResponse  updateUser(UUID id, UserCreateRequest request);

    UserResponse  getUserById(UUID id);

    List<UserResponse > getAllUsers();

    void disableUser(UUID id);
}
