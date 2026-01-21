package com.toyza.service.interfaces;

import com.toyza.dto.request.LoginRequest;
import com.toyza.dto.request.RegisterRequest;
import com.toyza.dto.internal.AuthTokenPair;


public interface AuthService {

    AuthTokenPair login(LoginRequest request);

    AuthTokenPair refreshToken(String refreshToken);

    void logout(String refreshToken);

    void register(RegisterRequest request);


}
