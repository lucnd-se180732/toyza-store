package com.toyza.entity;

import com.toyza.Enums.Privilege;
import com.toyza.Enums.Provider;
import com.toyza.Enums.Role;
import com.toyza.Enums.Status;
import jakarta.persistence.*;
import lombok.*;

import java.util.Set;
import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name = "users")
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class User {

    @Id
    @Column(name = "id", nullable = false)
    private UUID id;

    private String firstName;

    private String lastName;

    private String email;

    private String password;

    private String phone;

    @Enumerated(EnumType.STRING)
    private Role role;

    private String gender;

    private String address;

    @Enumerated(EnumType.STRING)
    private Provider provider;

    @Enumerated(EnumType.STRING)
    private Status status;

    private Privilege privilege;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "user_voucher",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "voucher_id")
    )
    private Set<Voucher> vouchers;

}
