package com.toyza.entity;

import com.toyza.enums.Status;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name = "feedback")
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class FeedBack {

    @Id
    @Column(name = "id", nullable = false)
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private Integer rating;

    @Column(length = 1000, columnDefinition = "nvarchar(1000)")
    private String comment;

    private Status status;

    private LocalDateTime created;

    private LocalDateTime updated;

    private LocalDateTime deletedAt;

    @Builder.Default
    private Boolean isApproved = false;

    @Builder.Default
    private Integer likeCount = 0;

    @Builder.Default
    private Integer reportCount = 0;

    @Column(length = 1000, columnDefinition = "nvarchar(1000)")
    private String sellerReply;

    private LocalDateTime sellerReplyAt;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_user")
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_toy")
    private Toys toys;

}
