package com.toyza.entity;

import com.toyza.enums.Privilege;
import com.toyza.enums.Provider;
import com.toyza.enums.Role;
import com.toyza.enums.Status;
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
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private String firstName;

    private String lastName;

    private String email;

    @Column(nullable = true)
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

    @Enumerated(EnumType.STRING)
    private Privilege privilege;

    private boolean enabled = true;

    private boolean accountNonLocked = true;

    private boolean profileCompleted = false;

    @OneToOne(mappedBy = "user", cascade = CascadeType.ALL)
    private Cart cart;

    @OneToOne(mappedBy = "user", cascade = CascadeType.ALL)
    private WishList wishList;

    @ManyToMany
    @JoinTable(
            name = "user_voucher",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "voucher_id")
    )
    private Set<Voucher> vouchers;

}
