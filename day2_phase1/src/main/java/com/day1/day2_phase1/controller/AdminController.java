package com.day1.day2_phase1.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/admin")
public class AdminController {

    @GetMapping("/stats")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Map<String, String>> getSystemStats() {
        return ResponseEntity.ok(Map.of(
                "status", "ACTIVE",
                "mode", "ADMINISTRATIVE",
                "message", "Welcome Admin! Access granted to administrative control panel."
        ));
    }

    @GetMapping("/users")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Map<String, Object>> getRegisteredUsers() {
        return ResponseEntity.ok(Map.of(
                "totalUsers", 2,
                "users", Map.of(
                        "user", "ROLE_USER",
                        "admin", "ROLE_ADMIN"
                )
        ));
    }
}
