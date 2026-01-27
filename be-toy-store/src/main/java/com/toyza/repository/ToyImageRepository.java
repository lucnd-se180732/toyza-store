package com.toyza.repository;

import com.toyza.entity.ToyImage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface ToyImageRepository extends JpaRepository<ToyImage, Long> {
    List<ToyImage> findByToyId(UUID toyId);

    boolean existsByToyIdAndIsPrimaryTrue(UUID toyId);
    
    Optional<ToyImage> findByToyIdAndIsPrimaryTrue(UUID toyId);
}
