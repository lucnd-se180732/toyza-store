package com.toyza.repository;

import com.toyza.entity.Order;
import com.toyza.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface OrderRepository extends JpaRepository<Order, UUID> {

    Optional<Order> findByIdAndUserId(UUID orderId, UUID userId);

    List<Order> findByUserIdOrderByOrderDateDesc(UUID userId);

}
