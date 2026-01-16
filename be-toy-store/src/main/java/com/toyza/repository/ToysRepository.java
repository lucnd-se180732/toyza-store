package com.toyza.repository;

import com.toyza.entity.Toys;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface ToysRepository extends JpaRepository<Toys, UUID> {
}
