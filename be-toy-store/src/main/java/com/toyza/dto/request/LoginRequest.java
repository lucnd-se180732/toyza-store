package com.toyza.dto.request;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class LoginRequest {
    private String identifier; // email hoặc phone
    private String password;
}
