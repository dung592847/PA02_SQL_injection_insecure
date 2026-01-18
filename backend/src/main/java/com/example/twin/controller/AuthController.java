package com.example.twin.controller;

import com.example.twin.entity.User;
import com.example.twin.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    @PersistenceContext
    private EntityManager entityManager;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody User loginUser) {
        // VULNERABLE SQL: String concatenation allows SQL Injection
        // Try: username: ' OR '1'='1 password: ' OR '1'='1
        String sql = "SELECT * FROM users WHERE username = '" + loginUser.getUsername() + "' AND password = '"
                + loginUser.getPassword() + "'";

        System.out.println("Executing SQL: " + sql); // Access logs to see the query

        try {
            List<User> users = entityManager.createNativeQuery(sql, User.class).getResultList();
            if (!users.isEmpty()) {
                return ResponseEntity.ok(users.get(0));
            }
        } catch (Exception e) {
            // VULNERABLE: Sending detailed error messages to the client
            // This exposes database structure, query details, and system information
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Database Error: " + e.getMessage() + "\n\nExecuted Query: " + sql);
        }
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody User user) {
        if (userRepository.findByUsername(user.getUsername()).isPresent()) {
            return ResponseEntity.badRequest().body("Username already exists");
        }
        return ResponseEntity.ok(userRepository.save(user));
    }
}
