package com.toyza.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.toyza.enums.Status;
import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.util.Set;
import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name = "toy")
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Toys {

    @Id
    @Column(name = "id", nullable = false)
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false)
    private String name;

    private String description;

    private BigDecimal price;

    @Column(unique = true, nullable = false)
    private String sku;

    @Enumerated(EnumType.STRING)
    private Status status;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_category")
    private Category category;

    @JsonIgnore
    @ManyToMany(mappedBy = "toys")
    private Set<WishList> wishLists;

}
