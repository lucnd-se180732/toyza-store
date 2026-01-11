package com.toyza.entity;

import com.toyza.Enums.CartStatus;
import jakarta.persistence.*;
import lombok.*;

import java.util.Set;
import java.util.UUID;


@Getter
@Setter
@Entity
@Table(name = "orders")
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Cart {

    @Id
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
