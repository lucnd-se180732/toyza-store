package com.toyza.repository;

import com.toyza.entity.Toys;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ToysRepository extends JpaRepository<Toys, UUID> {
}
