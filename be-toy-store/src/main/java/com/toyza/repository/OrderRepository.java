package com.toyza.repository;

import com.toyza.entity.Order;
import com.toyza.enums.Status;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface OrderRepository extends JpaRepository<Order, UUID> {
    Optional<Order> findByUserIdAndStatus(UUID userId, Status status);
}
