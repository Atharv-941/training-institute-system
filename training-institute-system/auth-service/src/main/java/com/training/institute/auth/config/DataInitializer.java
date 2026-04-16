package com.training.institute.auth.config;

import com.training.institute.auth.model.Role;
import com.training.institute.auth.model.User;
import com.training.institute.auth.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {

    @Bean
    public CommandLineRunner initData(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            if (!userRepository.existsByUsername("ADMIN")) {
                User admin = new User();
                admin.setUsername("ADMIN");
                admin.setPassword(passwordEncoder.encode("admin123"));
                admin.setEmail("admin@institute.com");
                admin.setRole(Role.ADMIN);
                userRepository.save(admin);
                System.out.println("----------------------------------------");
                System.out.println(" DEFAULT ADMIN CREATED ");
                System.out.println(" Username: ADMIN");
                System.out.println(" Password: admin123");
                System.out.println("----------------------------------------");
            } else {
                // Ensure password is reset to default for debugging
                User admin = userRepository.findByUsername("ADMIN").get();
                admin.setPassword(passwordEncoder.encode("admin123"));
                userRepository.save(admin);
                System.out.println(" !!! ADMIN PASSWORD RESET TO DEFAULT !!! ");
            }
        };
    }
}
