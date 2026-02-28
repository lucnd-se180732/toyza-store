package com.toyza.service.impl;

import com.toyza.entity.RolePrivilege;
import com.toyza.enums.Privilege;
import com.toyza.enums.Role;
import com.toyza.repository.RolePrivilegeRepository;
import com.toyza.service.interfaces.RolePrivilegeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RolePrivilegeServiceImpl
        implements RolePrivilegeService {

    private final RolePrivilegeRepository repository;

    @Override
    public List<Privilege> getPrivileges(Role role) {
        return repository.findByRole(role)
                .stream()
                .map(RolePrivilege::getPrivilege)
                .toList();
    }

    @Override
    @Transactional
    public void updatePrivileges(Role role, List<Privilege> privileges) {

        repository.deleteByRole(role);

        List<RolePrivilege> entities = privileges.stream()
                .map(p -> RolePrivilege.builder()
                        .role(role)
                        .privilege(p)
                        .build())
                .toList();

        repository.saveAll(entities);
    }
}
