package com.toyza.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.toyza.enums.Status;
import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.util.List;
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

    @JsonBackReference
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parent_id")
    private Toys parentToy;

    @JsonManagedReference
    @OneToMany(
        mappedBy = "parentToy",
        cascade = {CascadeType.PERSIST, CascadeType.MERGE}
    )
    private Set<Toys> childToys;

    @JsonIgnore
    @ManyToMany(mappedBy = "toys")
    private Set<WishList> wishLists;

    @OneToMany(
        mappedBy = "toy",
        cascade = CascadeType.ALL,
        orphanRemoval = true
    )
    private List<ToyImage> toyImages;

    // ===== HELPER METHODS =====
    public void addChild(Toys child) {
        child.setParentToy(this);
        this.childToys.add(child);
    }

    public void removeChild(Toys child) {
        child.setParentToy(null);
        this.childToys.remove(child);
    }

}
