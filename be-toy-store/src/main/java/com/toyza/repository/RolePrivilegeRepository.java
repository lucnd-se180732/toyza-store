package com.toyza.repository;

import com.toyza.entity.RolePrivilege;
import com.toyza.enums.Privilege;
import com.toyza.enums.Role;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RolePrivilegeRepository
        extends JpaRepository<RolePrivilege, Long> {

    List<RolePrivilege> findByRole(Role role);

    void deleteByRole(Role role);

    boolean existsByRoleAndPrivilege(Role role, Privilege privilege);
}

