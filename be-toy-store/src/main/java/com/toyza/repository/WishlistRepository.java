package com.toyza.repository;

import com.toyza.entity.WishList;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface WishlistRepository extends JpaRepository<WishList, UUID> {

    Optional<WishList> findByUserId(UUID userId);
}
