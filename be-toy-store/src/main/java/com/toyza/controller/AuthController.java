package com.toyza.controller;

import com.toyza.dto.request.LoginRequest;
import com.toyza.dto.request.RegisterRequest;
import com.toyza.dto.response.LoginResponse;
import com.toyza.dto.internal.AuthTokenPair;
import com.toyza.service.JwtService;
import com.toyza.service.interfaces.AuthService;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;
    private final JwtService jwtService;

    private static final int REFRESH_TOKEN_MAX_AGE = 7 * 24 * 60 * 60;

    // ================= LOGIN =================
    @PostMapping("/login")
    public LoginResponse login(
            @RequestBody LoginRequest request,
            HttpServletResponse response
    ) {
        AuthTokenPair tokenPair = authService.login(request);

        setRefreshCookie(response, tokenPair.getRefreshToken());

        return buildLoginResponse(tokenPair.getAccessToken());
    }

    // ================= REFRESH =================
    @PostMapping("/refresh")
    public LoginResponse refresh(
            @CookieValue(name = "refresh_token", required = false) String refreshToken,
            HttpServletResponse response
    ) {
        AuthTokenPair tokenPair = authService.refreshToken(refreshToken);

        setRefreshCookie(response, tokenPair.getRefreshToken());

        return buildLoginResponse(tokenPair.getAccessToken());
    }

    // ================= LOGOUT =================
    @PostMapping("/logout")
    public void logout(
            @CookieValue(name = "refresh_token", required = false) String refreshToken,
            HttpServletResponse response
    ) {
        authService.logout(refreshToken);
        clearRefreshCookie(response);
    }

    // ================= REGISTER =================
    @PostMapping("/register")
    public void register(@Valid @RequestBody RegisterRequest request) {
        authService.register(request);
    }

    // ================= HELPERS =================
    private LoginResponse buildLoginResponse(String accessToken) {
        long expiresAt = jwtService.extractExpiration(accessToken).getTime();
        long expiresIn = (expiresAt - System.currentTimeMillis()) / 1000;

        return LoginResponse.builder()
                .accessToken(accessToken)
                .expiresAt(expiresAt)
                .expiresIn(expiresIn)
                .build();
    }

    private void setRefreshCookie(HttpServletResponse response, String refreshToken) {
        Cookie cookie = new Cookie("refresh_token", refreshToken);
        cookie.setHttpOnly(true);
        cookie.setSecure(false); // true nếu HTTPS
        cookie.setPath("/");
        cookie.setMaxAge(REFRESH_TOKEN_MAX_AGE);
        cookie.setAttribute("SameSite", "Strict");
        response.addCookie(cookie);
    }

    private void clearRefreshCookie(HttpServletResponse response) {
        Cookie cookie = new Cookie("refresh_token", null);
        cookie.setHttpOnly(true);
        cookie.setSecure(false);
        cookie.setPath("/");
        cookie.setMaxAge(0);
        cookie.setAttribute("SameSite", "Strict");
        response.addCookie(cookie);
    }
}

