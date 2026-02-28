package com.toyza.service.interfaces;

import com.toyza.enums.Privilege;
import com.toyza.enums.Role;

import java.util.List;

public interface RolePrivilegeService {
    List<Privilege> getPrivileges(Role role);
    void updatePrivileges(Role role, List<Privilege> privileges);
}
