package com.toyza.repository;

import com.toyza.entity.Conversation;
import jakarta.persistence.LockModeType;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;

public interface ConversationRepository extends JpaRepository<Conversation, UUID> {

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    Optional<Conversation> findById(UUID id);

    List<Conversation> findByStatus(String status);

    @Query("""
    SELECT c.staffId
    FROM Conversation c
    WHERE c.staffId IN :staffIds
      AND c.status = com.toyza.enums.ConversationStatus.OPEN
    GROUP BY c.staffId
    ORDER BY COUNT(c.id) ASC
""")
    List<UUID> findLeastBusyStaffIds(
            @Param("staffIds") Set<UUID> staffIds,
            Pageable pageable
    );
}
