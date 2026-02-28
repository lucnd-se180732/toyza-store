package com.toyza.initializer;

import com.toyza.entity.User;
import com.toyza.enums.Provider;
import com.toyza.enums.Role;
import com.toyza.enums.Status;
import com.toyza.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {

        String adminEmail = "admin@toyza.com";
        String adminPhone = "0909000000";

        if (userRepository.existsByEmail(adminEmail)) {
            return;
        }

        User admin = User.builder()
                .firstName("System")
                .lastName("Admin")
                .email(adminEmail)
                .phone(adminPhone)
                .password(passwordEncoder.encode("admin123"))
                .role(Role.ADMIN)
                .provider(Provider.SYSTEM)
                .status(Status.ACTIVE)
                .enabled(true)
                .accountNonLocked(true)
                .build();

        userRepository.save(admin);

        System.out.println(">>> Default ADMIN account created");
    }
}
