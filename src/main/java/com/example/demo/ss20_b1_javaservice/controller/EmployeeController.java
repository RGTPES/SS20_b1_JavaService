package com.example.demo.ss20_b1_javaservice.controller;

import java.util.List;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.ss20_b1_javaservice.dto.EmployeeProfileResponse;
import com.example.demo.ss20_b1_javaservice.entity.Employee;
import com.example.demo.ss20_b1_javaservice.repository.EmployeeRepository;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeRepository employeeRepository;

    public EmployeeController(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @GetMapping("/me")
    public EmployeeProfileResponse me(Authentication authentication) {
        return EmployeeProfileResponse.from((Employee) authentication.getPrincipal());
    }

    @GetMapping
    public List<EmployeeProfileResponse> findAll() {
        return employeeRepository.findAll().stream()
            .map(EmployeeProfileResponse::from)
            .toList();
    }
}
