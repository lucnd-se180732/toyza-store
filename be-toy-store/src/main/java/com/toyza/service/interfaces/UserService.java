package com.toyza.service.interfaces;

import com.toyza.dto.request.UserCreateRequest;
import com.toyza.dto.response.UserMeResponse;
import com.toyza.dto.response.UserResponse;

import java.util.List;
import java.util.UUID;

public interface UserService {

    UserResponse createUser(UserCreateRequest request);

    UserResponse  updateUser(UUID id, UserCreateRequest request);

    UserResponse  getUserById(UUID id);

    List<UserResponse > getAllUsers();

    void disableUser(UUID id);

    UserMeResponse getCurrentUser();
}
