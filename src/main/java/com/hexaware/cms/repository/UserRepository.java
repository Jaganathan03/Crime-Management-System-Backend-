package com.hexaware.cms.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.hexaware.cms.model.User;

@Repository
public interface UserRepository extends JpaRepository<User, Integer> {

    // Find user by email — used for login
    Optional<User> findByEmail(String email);

    // Check if email already exists — used during registration
    boolean existsByEmail(String email);

    // Check if aadhaar already exists — used during registration
    boolean existsByAadhaarNumber(String aadhaarNumber);

    // Check if PAN already exists — used during registration
    boolean existsByPanNumber(String panNumber);

}