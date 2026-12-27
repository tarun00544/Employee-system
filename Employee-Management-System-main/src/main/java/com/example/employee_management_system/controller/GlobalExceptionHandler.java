package com.example.employee_management_system.controller;

import java.util.Map;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.example.employee_management_system.service.EmployeeNotFoundException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // Handle employee not found exception
    @ExceptionHandler(EmployeeNotFoundException.class)
    public ResponseEntity<Map<String, String>> handleEmployeeNotFound(
            EmployeeNotFoundException ex) {

        Map<String, String> response = Map.of(
                "error", "Employee Not Found",
                "message", ex.getMessage()
        );

        return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
    }

    // Handle duplicate employee code or email
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<Map<String, String>> handleDataIntegrityException(
            DataIntegrityViolationException ex) {

        Map<String, String> response = Map.of(
                "error", "Database Constraint Violation",
                "message", "Employee code or email may already exist."
        );

        return new ResponseEntity<>(response, HttpStatus.CONFLICT);
    }

    // Handle other unexpected exceptions
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, String>> handleGeneralException(
            Exception ex) {

        Map<String, String> response = Map.of(
                "error", "Internal Server Error",
                "message", "Something went wrong."
        );

        return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
