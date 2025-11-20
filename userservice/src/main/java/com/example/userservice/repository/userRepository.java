package com.example.userservice.repository;

import jakarta.persistence.Entity;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.userservice.model.User;
import java.util.Optional;

public interface userRepository extends JpaRepository<User,Integer> {
    boolean existsByEmail(String Email);
    Optional<User> findByEmail(String email);

}

