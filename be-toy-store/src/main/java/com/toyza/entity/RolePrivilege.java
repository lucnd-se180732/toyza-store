package com.toyza.entity;

import com.toyza.enums.Privilege;
import com.toyza.enums.Role;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "role_privileges")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RolePrivilege {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Privilege privilege;
}
