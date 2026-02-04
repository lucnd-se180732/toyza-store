package com.toyza.entity;

import com.toyza.enums.SenderType;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "message")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Message {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "conversation_id", nullable = false)
    private Conversation conversation;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private SenderType senderType; // CUSTOMER, STAFF

    @Column(nullable = false)
    private UUID senderId;

    @Column(columnDefinition = "NVARCHAR(MAX)")
    private String content;

    @Column(name = "attachment_url")
    private List<String> attachmentUrls;

    private LocalDateTime createdAt;

    @PrePersist
    void prePersist() {
        this.createdAt = LocalDateTime.now();
    }

}

