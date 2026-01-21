package com.toyza.dto.internal;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class AuthTokenPair {
    private final String accessToken;
    private final String refreshToken;
}
