package com.toyza.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.Set;
import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name = "wishlist")
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class WishList {

    @Id
    @Column(name = "id", nullable = false)
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @OneToOne(cascade = CascadeType.ALL)
    @MapsId
    private User user;

    @ManyToMany(cascade = CascadeType.ALL)
    @JoinTable(
            name = "wishlist_toys",
            joinColumns = @JoinColumn(name = "id_wishlist"),
            inverseJoinColumns = @JoinColumn(name = "id_toys")
    )
    private Set<Toys> toys;



}
