package com.toyza.service.impl;

import com.toyza.DTO.Request.LoginRequest;
import com.toyza.DTO.Request.RegisterRequest;
import com.toyza.DTO.Request.UserCreateRequest;
import com.toyza.DTO.Response.LoginResponse;
import com.toyza.DTO.Response.UserResponse;
import com.toyza.entity.RefreshToken;
import com.toyza.entity.User;
import com.toyza.enums.Provider;
import com.toyza.enums.Role;
import com.toyza.enums.Status;
import com.toyza.exception.ConflictException;
import com.toyza.exception.UnauthorizedException;
import com.toyza.repository.RefreshTokenRepository;
import com.toyza.repository.UserRepository;
import com.toyza.service.JwtService;
import com.toyza.service.interfaces.AuthService;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import com.toyza.exception.BadRequestException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final RefreshTokenRepository refreshTokenRepository;
    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;

    private final long REFRESH_TOKEN_EXP = 7 * 24 * 60 * 60; // 7 ngày

    @Override
    public LoginResponse login(LoginRequest request, HttpServletResponse response) {

        String identifier = request.getIdentifier();

        User user = userRepository.findByEmail(identifier)
                .or(() -> userRepository.findByPhone(identifier))
                .orElseThrow(() ->
                        new UnauthorizedException("Thông tin đăng nhập không hợp lệ"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new UnauthorizedException("Thông tin đăng nhập không hợp lệ");
        }

        String accessToken = jwtService.generateAccessToken(user);
        String refreshToken = UUID.randomUUID().toString();

        refreshTokenRepository.deleteByUser(user);

        RefreshToken token = RefreshToken.builder()
                .user(user)
                .token(refreshToken)
                .expiryDate(Instant.now().plusSeconds(REFRESH_TOKEN_EXP))
                .build();

        refreshTokenRepository.save(token);

        Cookie cookie = new Cookie("refresh_token", refreshToken);
        cookie.setHttpOnly(true);
        cookie.setSecure(false); // true nếu HTTPS
        cookie.setPath("/api/auth");
        cookie.setMaxAge((int) REFRESH_TOKEN_EXP);

        response.addCookie(cookie);

        long expiresAt = jwtService.extractExpiration(accessToken).getTime();
        long expiresIn = (expiresAt - System.currentTimeMillis()) / 1000;

        return LoginResponse.builder()
                .accessToken(accessToken)
                .expiresAt(expiresAt)
                .expiresIn(expiresIn)
                .build();
    }

    @Override
    public LoginResponse refreshToken(String refreshToken) {

        RefreshToken token = refreshTokenRepository.findByToken(refreshToken)
                .orElseThrow(() ->
                        new UnauthorizedException("Refresh token không hợp lệ hoặc đã hết hạn"));

        if (token.getExpiryDate().isBefore(Instant.now())) {
            throw new UnauthorizedException("Refresh token không hợp lệ hoặc đã hết hạn");
        }

        String accessToken = jwtService.generateAccessToken(token.getUser());

        long expiresAt = jwtService.extractExpiration(accessToken).getTime();
        long expiresIn = (expiresAt - System.currentTimeMillis()) / 1000;

        return LoginResponse.builder()
                .accessToken(accessToken)
                .expiresAt(expiresAt)
                .expiresIn(expiresIn)
                .build();
    }

    @Override
    public void logout(String refreshToken) {

        if (refreshToken == null || refreshToken.isBlank()) {
            return;
        }

        refreshTokenRepository.findByToken(refreshToken)
                .ifPresent(refreshTokenRepository::delete);
    }

    @Override
    public void register(RegisterRequest request) {

        if (!request.getPassword().equals(request.getConfirmPassword())) {
            throw new BadRequestException("Password confirmation does not match");
        }

        if (userRepository.existsByPhone(request.getPhone())) {
            throw new ConflictException("Phone number already exists");
        }

        User user = User.builder()
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .gender(request.getGender())
                .email(request.getEmail())
                .phone(request.getPhone())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(Role.CUSTOMER)
                .provider(Provider.SYSTEM)
                .status(Status.ACTIVE)
                .enabled(true)
                .accountNonLocked(true)
                .build();

        userRepository.save(user);
    }



}
