package com.toyza.entity;

import com.toyza.enums.CartStatus;
import jakarta.persistence.*;
import lombok.*;

import java.util.Set;
import java.util.UUID;


@Getter
@Setter
@Entity
@Table(name = "carts")
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Cart {

    @Id
    private UUID id;

    @Enumerated(EnumType.STRING)
    private CartStatus status;

    @OneToOne(fetch = FetchType.LAZY)
    @MapsId
    private User user;

    @OneToMany(mappedBy = "cart", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<OrderItem> orderItem;


}
