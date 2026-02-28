package com.toyza.initializer;

import com.toyza.entity.RolePrivilege;
import com.toyza.enums.Privilege;
import com.toyza.enums.Role;
import com.toyza.repository.RolePrivilegeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class RolePrivilegeSeeder implements ApplicationRunner {

    private final RolePrivilegeRepository rolePrivilegeRepository;

    @Override
    public void run(ApplicationArguments args) {

        // Lặp qua toàn bộ privilege trong hệ thống
        for (Privilege privilege : Privilege.values()) {

            boolean exists = rolePrivilegeRepository
                    .existsByRoleAndPrivilege(Role.ADMIN, privilege);

            if (!exists) {
                RolePrivilege rp = new RolePrivilege();
                rp.setRole(Role.ADMIN);
                rp.setPrivilege(privilege);
                rolePrivilegeRepository.save(rp);
            }
        }
    }
}
