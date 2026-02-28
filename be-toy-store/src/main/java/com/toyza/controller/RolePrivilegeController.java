package com.toyza.controller;

import com.toyza.enums.Privilege;
import com.toyza.enums.Role;
import com.toyza.service.interfaces.RolePrivilegeService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/roles")
@RequiredArgsConstructor
public class RolePrivilegeController {

    private final RolePrivilegeService service;

    @GetMapping
    @PreAuthorize("hasAuthority('ROLE_MANAGE')")
    public List<Role> getRoles() {
        return List.of(Role.values());
    }

    @GetMapping("/privileges")
    @PreAuthorize("hasAuthority('PERMISSION_MANAGE')")
    public List<Privilege> getPrivileges() {
        return List.of(Privilege.values());
    }

    @GetMapping("/{role}/privileges")
    @PreAuthorize("hasAuthority('PERMISSION_MANAGE')")
    public List<Privilege> getRolePrivileges(@PathVariable Role role) {
        return service.getPrivileges(role);
    }

    @PutMapping("/{role}/privileges")
    @PreAuthorize("hasAuthority('PERMISSION_MANAGE')")
    public void updateRolePrivileges(
            @PathVariable Role role,
            @RequestBody List<Privilege> privileges
    ) {
        service.updatePrivileges(role, privileges);
    }
}
