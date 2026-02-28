package com.toyza.service.impl;

import com.toyza.dto.request.UserCreateRequest;
import com.toyza.dto.response.UserMeResponse;
import com.toyza.dto.response.UserResponse;
import com.toyza.entity.User;
import com.toyza.enums.Provider;
import com.toyza.enums.Status;
import com.toyza.exception.ConflictException;
import com.toyza.exception.NotFoundException;
import com.toyza.repository.UserRepository;
import com.toyza.security.SecurityUtils;
import com.toyza.service.interfaces.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public UserResponse createUser(UserCreateRequest request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new ConflictException("Email already exists");
        }

        if (userRepository.existsByPhone(request.getPhone())) {
            throw new ConflictException("Phone already exists");
        }

        User user = User.builder()
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .gender(request.getGender())
                .address(request.getAddress())
                .email(request.getEmail())
                .phone(request.getPhone())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(request.getRole())
                .provider(Provider.SYSTEM)
                .status(Status.ACTIVE)
                .enabled(request.isEnabled())
                .accountNonLocked(request.isAccountNonLocked())
                .build();

        userRepository.save(user);
        return toUserResponse(user);
    }

    @Override
    public UserResponse updateUser(UUID id, UserCreateRequest request) {

        User user = userRepository.findById(id)
                .orElseThrow(() ->
                        new NotFoundException("User không tồn tại"));

        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setGender(request.getGender());
        user.setAddress(request.getAddress());
        user.setPhone(request.getPhone());
        user.setRole(request.getRole());
        user.setEnabled(request.isEnabled());
        user.setAccountNonLocked(request.isAccountNonLocked());

        userRepository.save(user);

        return toUserResponse(user);
    }


    @Override
    public UserResponse getUserById(UUID id) {

        User user = userRepository.findById(id)
                .orElseThrow(() ->
                        new NotFoundException("User không tồn tại"));

        return toUserResponse(user);
    }

    @Override
    public List<UserResponse> getAllUsers() {

        return userRepository.findAll()
                .stream()
                .map(this::toUserResponse)
                .toList();
    }

    @Override
    public void disableUser(UUID id) {

        User user = userRepository.findById(id)
                .orElseThrow(() ->
                        new NotFoundException("User không tồn tại"));

        user.setEnabled(false);
        userRepository.save(user);
    }

    @Override
    public UserMeResponse getCurrentUser() {

        User user = SecurityUtils.currentUser();

        return UserMeResponse.builder()
                .id(user.getId())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .email(user.getEmail())
                .phone(user.getPhone())
                .role(user.getRole())
                .build();
    }

    private UserResponse toUserResponse(User user) {
        return UserResponse.builder()
                .id(user.getId())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .gender(user.getGender())
                .address(user.getAddress())
                .email(user.getEmail())
                .phone(user.getPhone())
                .role(user.getRole())
                .provider(user.getProvider())
                .status(user.getStatus())
                .enabled(user.isEnabled())
                .accountNonLocked(user.isAccountNonLocked())
                .profileCompleted(user.isProfileCompleted()
                )
                .build();
    }
}
