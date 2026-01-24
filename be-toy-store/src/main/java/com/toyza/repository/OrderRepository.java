package com.toyza.repository;

import com.toyza.entity.Order;
import com.toyza.entity.User;
import com.toyza.enums.OrderStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface OrderRepository extends JpaRepository<Order, UUID> {

    Optional<Order> findByIdAndUserId(UUID orderId, UUID userId);

    List<Order> findByUserIdOrderByOrderDateDesc(UUID userId);

    @Modifying
    @Query("""
    update Order o
    set o.status = :status
    where o.id = :orderId
      and o.status = 'PENDING_PAYMENT'
""")
    int updateStatusIfPending(UUID orderId, OrderStatus status);


}
