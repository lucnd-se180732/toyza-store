package com.toyza.service.impl;

import com.toyza.dto.Request.LoginRequest;
import com.toyza.dto.Request.RegisterRequest;
import com.toyza.dto.Response.LoginResponse;
import com.toyza.dto.internal.AuthTokenPair;
import com.toyza.entity.RefreshToken;
import com.toyza.entity.User;
import com.toyza.enums.Provider;
import com.toyza.enums.Role;
import com.toyza.enums.Status;
import com.toyza.exception.BadRequestException;
import com.toyza.exception.ConflictException;
import com.toyza.exception.UnauthorizedException;
import com.toyza.repository.RefreshTokenRepository;
import com.toyza.repository.UserRepository;
import com.toyza.service.JwtService;
import com.toyza.service.interfaces.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final RefreshTokenRepository refreshTokenRepository;
    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;

    private static final long REFRESH_TOKEN_EXP = 7 * 24 * 60 * 60;

    // ================= LOGIN =================
    @Override
    @Transactional
    public AuthTokenPair login(LoginRequest request) {

        User user = userRepository.findByEmail(request.getIdentifier())
                .or(() -> userRepository.findByPhone(request.getIdentifier()))
                .orElseThrow(() -> new UnauthorizedException("Thông tin đăng nhập không hợp lệ"));

        if (!user.isEnabled() || user.getStatus() != Status.ACTIVE) {
            throw new UnauthorizedException("Tài khoản bị khóa hoặc vô hiệu hóa");
        }

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new UnauthorizedException("Thông tin đăng nhập không hợp lệ");
        }

        String accessToken = jwtService.generateAccessToken(user);
        String refreshToken = UUID.randomUUID().toString();

        refreshTokenRepository.deleteByUser(user);

        refreshTokenRepository.save(
                RefreshToken.builder()
                        .user(user)
                        .token(refreshToken)
                        .expiryDate(Instant.now().plusSeconds(REFRESH_TOKEN_EXP))
                        .build()
        );

        return new AuthTokenPair(accessToken, refreshToken);
    }

    // ================= REFRESH =================
    @Override
    @Transactional
    public AuthTokenPair refreshToken(String refreshToken) {

        if (refreshToken == null || refreshToken.isBlank()) {
            throw new UnauthorizedException("Refresh token not found");
        }

        RefreshToken token = refreshTokenRepository.findByToken(refreshToken)
                .orElseThrow(() -> new UnauthorizedException("Refresh token không hợp lệ hoặc đã hết hạn"));

        if (token.getExpiryDate().isBefore(Instant.now())) {
            refreshTokenRepository.delete(token);
            throw new UnauthorizedException("Refresh token không hợp lệ hoặc đã hết hạn");
        }

        User user = token.getUser();

        if (!user.isEnabled() || user.getStatus() != Status.ACTIVE) {
            throw new UnauthorizedException("Tài khoản bị khóa");
        }

        // ROTATE refresh token
        String newRefreshToken = UUID.randomUUID().toString();
        token.setToken(newRefreshToken);
        token.setExpiryDate(Instant.now().plusSeconds(REFRESH_TOKEN_EXP));
        refreshTokenRepository.save(token);

        String accessToken = jwtService.generateAccessToken(user);

        return new AuthTokenPair(accessToken, newRefreshToken);
    }

    // ================= LOGOUT =================
    @Override
    @Transactional
    public void logout(String refreshToken) {
        if (refreshToken == null || refreshToken.isBlank()) return;
        refreshTokenRepository.findByToken(refreshToken)
                .ifPresent(refreshTokenRepository::delete);
    }

    // ================= REGISTER =================
    @Override
    public void register(RegisterRequest request) {

        if (!request.getPassword().equals(request.getConfirmPassword())) {
            throw new BadRequestException("Password confirmation does not match");
        }

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new ConflictException("Email already exists");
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
