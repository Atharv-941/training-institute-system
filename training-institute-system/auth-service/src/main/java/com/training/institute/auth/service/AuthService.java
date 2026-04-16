package com.training.institute.auth.service;

import com.training.institute.auth.config.JwtUtil;
import com.training.institute.auth.dto.AuthRequest;
import com.training.institute.auth.dto.AuthResponse;
import com.training.institute.auth.dto.RegisterRequest;
import com.training.institute.auth.model.Role;
import com.training.institute.auth.model.User;
import com.training.institute.auth.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private AuthenticationManager authenticationManager;

    public AuthResponse register(RegisterRequest request) {
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new RuntimeException("Username already exists");
        }

        if (request.getRole() == Role.ADMIN) {
            throw new RuntimeException("Admin registration is not allowed via this portal.");
        }

        User user = new User();
        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setEmail(request.getEmail());
        user.setMobileNumber(request.getMobileNumber());
        user.setSpecialization(request.getSpecialization());
        user.setRole(request.getRole());

        userRepository.save(user);

        String token = jwtUtil.generateToken(user.getUsername(), user.getRole().name(), user.getId());
        return new AuthResponse(token, user.getUsername(), user.getRole(), user.getId());
    }

    public AuthResponse login(AuthRequest request) {
        System.out.println("Login attempt for: " + request.getUsername());
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword()));

        User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));

        String token = jwtUtil.generateToken(user.getUsername(), user.getRole().name(), user.getId());
        return new AuthResponse(token, user.getUsername(), user.getRole(), user.getId());
    }

    public java.util.List<User> getUsersByRole(Role role) {
        return userRepository.findByRole(role);
    }

    public User getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));
    }

    public void bulkUploadStudents(org.springframework.web.multipart.MultipartFile file) {
        try (java.io.Reader reader = new java.io.InputStreamReader(file.getInputStream())) {
            com.opencsv.bean.CsvToBean<RegisterRequest> csvToBean = new com.opencsv.bean.CsvToBeanBuilder<RegisterRequest>(
                    reader)
                    .withType(RegisterRequest.class)
                    .withIgnoreLeadingWhiteSpace(true)
                    .build();

            java.util.List<RegisterRequest> students = csvToBean.parse();

            for (RegisterRequest req : students) {
                if (!userRepository.existsByUsername(req.getUsername())) {
                    User user = new User();
                    user.setUsername(req.getUsername());
                    user.setPassword(passwordEncoder.encode(req.getPassword())); // Handle plain text password from CSV
                    user.setEmail(req.getEmail());
                    user.setMobileNumber(req.getMobileNumber());
                    user.setRole(Role.STUDENT); // Force role to STUDENT
                    userRepository.save(user);
                }
            }
        } catch (Exception e) {
            throw new RuntimeException("Failed to upload CSV data: " + e.getMessage());
        }
    }

    public void forgotPassword(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found with email: " + email));

        String token = java.util.UUID.randomUUID().toString();
        user.setResetToken(token);
        userRepository.save(user);

        // Mock Email Sending
        System.out.println("==================================================");
        System.out.println("PASSWORD RESET LINK FOR " + email);
        System.out.println("http://localhost:8080/reset_password.html?token=" + token);
        System.out.println("==================================================");
    }

    public void resetPassword(String token, String newPassword) {
        User user = userRepository.findByResetToken(token)
                .orElseThrow(() -> new RuntimeException("Invalid or expired reset token"));

        user.setPassword(passwordEncoder.encode(newPassword));
        user.setResetToken(null); // Invalidate token
        userRepository.save(user);
    }
}
