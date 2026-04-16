package com.training.institute.auth.controller;

import com.training.institute.auth.dto.AuthRequest;
import com.training.institute.auth.dto.AuthResponse;
import com.training.institute.auth.dto.RegisterRequest;
import com.training.institute.auth.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")

public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@RequestBody RegisterRequest request) {
        return ResponseEntity.ok(authService.register(request));
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody AuthRequest request) {
        return ResponseEntity.ok(authService.login(request));
    }

    @GetMapping("/users/{role}")
    public ResponseEntity<java.util.List<com.training.institute.auth.model.User>> getUsersByRole(
            @PathVariable String role) {
        try {
            com.training.institute.auth.model.Role roleEnum = com.training.institute.auth.model.Role
                    .valueOf(role.toUpperCase());
            return ResponseEntity.ok(authService.getUsersByRole(roleEnum));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping("/user/{id}")
    public ResponseEntity<com.training.institute.auth.model.User> getUserById(@PathVariable Long id) {
        return ResponseEntity.ok(authService.getUserById(id));
    }

    @PostMapping("/bulk-upload")
    public ResponseEntity<String> bulkUpload(
            @RequestParam("file") org.springframework.web.multipart.MultipartFile file) {
        authService.bulkUploadStudents(file);
        return ResponseEntity.ok("File uploaded and students created successfully.");
    }

    @PostMapping("/forgot-password")
    public ResponseEntity<String> forgotPassword(@RequestParam String email) {
        authService.forgotPassword(email);
        return ResponseEntity.ok("Reset link has been printed to server console.");
    }

    @PostMapping("/reset-password")
    public ResponseEntity<String> resetPassword(@RequestParam String token, @RequestParam String newPassword) {
        authService.resetPassword(token, newPassword);
        return ResponseEntity.ok("Password reset successfully. You can now login.");
    }
}
