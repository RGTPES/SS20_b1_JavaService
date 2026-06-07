package com.example.demo.ss20_b1_javaservice.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.ss20_b1_javaservice.entity.Employee;
import com.example.demo.ss20_b1_javaservice.entity.Token;
import com.example.demo.ss20_b1_javaservice.security.TokenType;

public interface TokenRepository extends JpaRepository<Token, Long> {

    Optional<Token> findByTokenValueAndTokenType(String tokenValue, TokenType tokenType);

    List<Token> findAllByEmployeeAndRevokedFalseAndExpiredFalse(Employee employee);
}
