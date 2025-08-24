package com.drapoz.springmart.repository;

import com.drapoz.springmart.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    // Method to find a user by their username
    Optional<User> findByUsername(String username);

    // Method to check if a user exists by username
    Boolean existsByUsername(String username);

    // Method to check if a user exists by email
    Boolean existsByEmail(String email);
}