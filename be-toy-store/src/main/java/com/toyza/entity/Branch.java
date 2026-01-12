package com.toyza.entity;

import com.toyza.enums.Status;
import jakarta.persistence.*;
import lombok.*;
import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name = "branchs")
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Branch {

    @Id
    @Column(unique = true, nullable = false)
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private String name;

    private String address;

    private Status status;





}
