package com.toyza.entity;

import com.toyza.enums.ConversationStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "conversation")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Conversation {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false)
    private UUID customerId;

    @Column
    private UUID staffId; // nullable khi chưa assign

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private ConversationStatus status; // OPEN, CLOSED

    private LocalDateTime createdAt;
    private LocalDateTime closedAt;

    @PrePersist
    void prePersist() {
        this.createdAt = LocalDateTime.now();
        this.status =ConversationStatus.OPEN;
    }
}
