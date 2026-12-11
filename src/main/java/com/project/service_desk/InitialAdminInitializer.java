
package com.project.service_desk;

import com.project.service_desk.entity.User;
import com.project.service_desk.enums.Roles;
import com.project.service_desk.repository.UserRepository;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.beans.factory.annotation.Value;

import java.util.Set;

@Component
public class InitialAdminInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Value("${initial.admin.employee-id}")
    private int employeeId;

    @Value("${initial.admin.name}")
    private String name;

    @Value("${initial.admin.email}")
    private String email;

    @Value("${initial.admin.password}")
    private String password;

    public InitialAdminInitializer(UserRepository userRepository,
                                   PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {

        boolean adminExists = userRepository.findAll()
                .stream()
                .anyMatch(user -> user.getRoles().contains(Roles.ADMIN));

        if (adminExists) {
            System.out.println("ADMIN already exists. Skipping initialization.");
            return;
        }

        User admin = new User();

        admin.setEmployeeId(employeeId);
        admin.setName(name);
        admin.setEmail(email);
        admin.setPassword(passwordEncoder.encode(password));

        admin.setRoles(Set.of(Roles.USER, Roles.ADMIN));

        userRepository.save(admin);

        System.out.println("Initial ADMIN created successfully.");
    }
}
