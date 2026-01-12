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
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Enumerated(EnumType.STRING)
    private CartStatus status;

    @OneToOne()
    @MapsId
    private User user;

    @OneToMany
    @JoinColumn(name = "id_order_item")
    private Set<OrderItem> orderItem;


}
