package com.example.twin.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String username;

    private String password; // Insecure for twin/demo purposes (plain text or simple), or should I encrypt?
    // "SQL_injection_insecure" context implies this might be intentionally
    // vulnerable or simple.
    // But I will keep it simple. Prompt didn't start security requirements, but
    // "Clone". I will use plain text to be simple unless specified.

    private String name;
    private String email;
}
