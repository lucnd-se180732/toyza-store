package com.toyza.service.interfaces;

import com.toyza.dto.Request.LoginRequest;
import com.toyza.dto.Request.RegisterRequest;
import com.toyza.dto.Response.LoginResponse;
import com.toyza.dto.internal.AuthTokenPair;
import jakarta.servlet.http.HttpServletResponse;



public interface AuthService {

    AuthTokenPair login(LoginRequest request);

    AuthTokenPair refreshToken(String refreshToken);

    void logout(String refreshToken);

    void register(RegisterRequest request);


}
