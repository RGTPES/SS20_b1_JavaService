package com.example.demo.ss20_b1_javaservice.dto;

import java.util.List;

import com.example.demo.ss20_b1_javaservice.entity.Employee;
import com.example.demo.ss20_b1_javaservice.entity.Role;

public record EmployeeProfileResponse(
    Long id,
    String username,
    boolean active,
    List<String> roles
) {
    public static EmployeeProfileResponse from(Employee employee) {
        return new EmployeeProfileResponse(
            employee.getId(),
            employee.getUsername(),
            employee.isActive(),
            employee.getRoles().stream()
                .map(Role::getName)
                .toList()
        );
    }
}
