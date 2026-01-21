package com.toyza.dto.request;


import com.toyza.enums.Role;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserCreateRequest {

    private String firstName;
    private String lastName;
    private String gender;
    private String address;
    private String email;
    private String phone;
    private String password;
    private Role role;
    private boolean enabled;
    private boolean accountNonLocked;
}