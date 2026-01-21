package com.toyza.dto.response;


import com.toyza.enums.Provider;
import com.toyza.enums.Role;
import com.toyza.enums.Status;
import lombok.*;

import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserResponse {

    private UUID id;

    private String firstName;
    private String lastName;
    private String gender;
    private String address;
    private String email;
    private String phone;
    private Role role;
    private Status status;
    private Provider provider;
    private boolean enabled;
    private boolean accountNonLocked;
    private boolean profileCompleted;
}
