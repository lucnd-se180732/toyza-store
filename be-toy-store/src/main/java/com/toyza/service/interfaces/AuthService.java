package com.toyza.service.interfaces;

import com.toyza.DTO.Request.LoginRequest;
import com.toyza.DTO.Request.RegisterRequest;
import com.toyza.DTO.Response.LoginResponse;
import jakarta.servlet.http.HttpServletResponse;



public interface AuthService {

    LoginResponse login(LoginRequest request, HttpServletResponse response);

    LoginResponse refreshToken(String refreshToken);

    void logout(String refreshToken);
    void register(RegisterRequest request);


}
