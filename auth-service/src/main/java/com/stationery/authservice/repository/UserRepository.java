package com.stationery.authservice.repository;

import com.stationery.authservice.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repository for User entity.
 * Spring Data JPA provides all CRUD operations automatically.
 */
@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    // Find user by email — used during login
    Optional<User> findByEmail(String email);

    // Check if email already exists — used during registration
    boolean existsByEmail(String email);
}