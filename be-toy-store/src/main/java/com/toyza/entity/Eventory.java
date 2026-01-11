package com.toyza.entity;


import com.toyza.Enums.Status;
import jakarta.persistence.*;
import lombok.*;
import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name = "eventory")
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Eventory {

    @Id
    @Column(name = "id", nullable = false)
    private UUID id;

    private Integer quantity;

    private Status status;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_toy")
    private Toys toys;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_branch")
    private Branch branch;


}
