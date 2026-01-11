package com.toyza.entity;

import com.toyza.Enums.Status;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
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
    private UUID id;

    private String name;

    private String address;

    private Status status;





}
