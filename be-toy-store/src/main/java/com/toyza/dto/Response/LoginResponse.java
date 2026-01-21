package com.toyza.dto.Response;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class LoginResponse {
    private String accessToken;

    private long expiresAt;

    private long expiresIn;

    private boolean profileCompleted;


}
