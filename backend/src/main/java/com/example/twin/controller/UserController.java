package com.example.twin.controller;

import com.example.twin.entity.User;
import com.example.twin.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @GetMapping
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @PostMapping
    public User createUser(@RequestBody User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return userRepository.save(user);
    }

    @jakarta.persistence.PersistenceContext
    private jakarta.persistence.EntityManager entityManager;

    @PutMapping("/{id}")
    @org.springframework.transaction.annotation.Transactional
    public ResponseEntity<?> updateUser(@PathVariable Long id, @RequestBody User userDetails) {
        // VULNERABLE SQL: String concatenation allows SQL Injection in Update
        // Example payload for email: "test@test.com', username = 'hacked"
        try {
            String sql = "UPDATE users SET " +
                    "name = '" + userDetails.getName() + "', " +
                    "email = '" + userDetails.getEmail() + "', " +
                    "username = '" + userDetails.getUsername() + "'";

            if (userDetails.getPassword() != null && !userDetails.getPassword().isEmpty()) {
                // Determine if we should hash strings or not.
                // Since login is raw SQL check against hash (broken) or injection (bypassed),
                // let's just save it as is or encoded. The previous code didn't encode in
                // update.
                // Let's keep it raw to make injection easier to read/reason about.
                sql += ", password = '" + userDetails.getPassword() + "'";
            }

            sql += " WHERE id = " + id;

            System.out.println("Executing SQL Update: " + sql);

            entityManager.createNativeQuery(sql).executeUpdate();

            // Clear cache to ensure we read the ACTUAL database state
            entityManager.clear();

            // Return updated user
            User updatedUser = entityManager.find(User.class, id);
            return ResponseEntity.ok(updatedUser);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(500).body("Error updating user");
        }
    }
}
