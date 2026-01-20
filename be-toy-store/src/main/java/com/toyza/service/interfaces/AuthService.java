package com.toyza.service.interfaces;


import com.toyza.dto.request.LoginRequest;
import com.toyza.dto.request.RegisterRequest;
import com.toyza.dto.response.LoginResponse;
import jakarta.servlet.http.HttpServletResponse;



public interface AuthService {

    LoginResponse login(LoginRequest request, HttpServletResponse response);

    LoginResponse refreshToken(String refreshToken);

    void logout(String refreshToken);
    void register(RegisterRequest request);


}
