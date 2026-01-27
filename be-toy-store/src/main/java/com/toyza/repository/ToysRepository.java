package com.toyza.repository;

import com.toyza.dto.response.ToyResponseDTO;
import com.toyza.entity.Category;
import com.toyza.entity.Toys;

import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface ToysRepository extends JpaRepository<Toys, UUID> {

    @EntityGraph(attributePaths = {"childToys", "toyImages"})
    Page<Toys> findAll(Pageable pageable);

    @EntityGraph(attributePaths = {"childToys", "toyImages"})
    @Query("""
        SELECT t
        FROM Toys t
        WHERE t.category = :category
    """)
    Page<Toys> findByCategory(Category category, Pageable pageable);

    boolean existsBySku(String sku);

    boolean existsBySkuAndIdNot(String sku, UUID id);

    @EntityGraph(attributePaths = {"childToys", "toyImages"})
    Optional<Toys> findToyById(UUID id);

    @EntityGraph(attributePaths = {"childToys", "toyImages"})
    @Query("""
        SELECT t
        FROM Toys t
        WHERE t.parentToy.id = :parentToyId
    """)
    Page<Toys> findByParentToyId(UUID parentToyId, Pageable pageable);

    @EntityGraph(attributePaths = {"childToys", "toyImages"})
    @Query("""
        SELECT t
        FROM Toys t
        WHERE t.parentToy IS NULL
        AND t.childToys IS NOT EMPTY
    """)
    Page<Toys> findToySets(Pageable pageable);

    @EntityGraph(attributePaths = {"childToys", "toyImages"})
    @Query("""
        SELECT t
        FROM Toys t
        WHERE t.parentToy IS NULL
        AND t.childToys IS EMPTY
    """)
    Page<Toys> findStandaloneToys(Pageable pageable);
    
}
