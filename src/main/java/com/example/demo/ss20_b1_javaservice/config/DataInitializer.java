package com.example.demo.ss20_b1_javaservice.config;

import java.util.LinkedHashSet;
import java.util.Set;

import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.example.demo.ss20_b1_javaservice.entity.Employee;
import com.example.demo.ss20_b1_javaservice.entity.Role;
import com.example.demo.ss20_b1_javaservice.repository.EmployeeRepository;
import com.example.demo.ss20_b1_javaservice.repository.RoleRepository;

@Configuration
public class DataInitializer {

    @Bean
    public ApplicationRunner seedDefaultEmployees(
        RoleRepository roleRepository,
        EmployeeRepository employeeRepository,
        PasswordEncoder passwordEncoder
    ) {
        return new ApplicationRunner() {
            @Override
            public void run(ApplicationArguments args) {
                Role adminRole = roleRepository.findByName("ROLE_ADMIN")
                    .orElseGet(() -> roleRepository.save(new Role("ROLE_ADMIN")));
                Role staffRole = roleRepository.findByName("ROLE_STAFF")
                    .orElseGet(() -> roleRepository.save(new Role("ROLE_STAFF")));

                if (employeeRepository.findByUsername("admin").isEmpty()) {
                    employeeRepository.save(new Employee(
                        "admin",
                        passwordEncoder.encode("admin123"),
                        true,
                        new LinkedHashSet<>(Set.of(adminRole, staffRole))
                    ));
                }

                if (employeeRepository.findByUsername("staff").isEmpty()) {
                    employeeRepository.save(new Employee(
                        "staff",
                        passwordEncoder.encode("staff123"),
                        true,
                        new LinkedHashSet<>(Set.of(staffRole))
                    ));
                }
            }
        };
    }
}
