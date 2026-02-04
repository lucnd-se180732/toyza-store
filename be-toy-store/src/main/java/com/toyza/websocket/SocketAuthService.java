package com.toyza.websocket;

import com.toyza.service.JwtService;
import com.toyza.exception.BusinessException;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class SocketAuthService {

    private final JwtService jwtService;

    public UserContext verify(String token) {

        if (token == null || token.isBlank()) {
            throw new BusinessException("Missing token");
        }

        if (!jwtService.isTokenValid(token)) {
            throw new BusinessException("Invalid token");
        }

        UUID userId = jwtService.extractUserId(token);
        String role = jwtService.extractRole(token);

        return new UserContext(userId, role);
    }
}
