package com.training.institute.auth.repository;

import com.training.institute.auth.model.Role;
import com.training.institute.auth.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);

    boolean existsByUsername(String username);

    List<User> findByRole(Role role);

    Optional<User> findByEmail(String email);

    Optional<User> findByResetToken(String resetToken);
}
