package com.toyza.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.toyza.entity.Branch;

public interface BranchRepository extends JpaRepository<Branch, UUID> {

}
