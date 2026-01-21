package com.toyza.repository;

import com.toyza.entity.Banner;
import com.toyza.entity.Branch;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface BranchRepository extends JpaRepository<Branch, UUID> {
}
