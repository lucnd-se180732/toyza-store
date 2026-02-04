package com.toyza.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name = "feedback_report")
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class FeedbackReport {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_feedback")
    private FeedBack feedback;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_user")
    private User user;

    @Column(length = 500, columnDefinition = "nvarchar(500)")
    private String reason;

    private LocalDateTime createdAt;

    @Builder.Default
    private Boolean resolved = false;
}
