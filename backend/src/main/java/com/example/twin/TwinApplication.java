package com.example.twin;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.boot.CommandLineRunner;
import com.example.twin.repository.UserRepository;
import com.example.twin.entity.User;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class TwinApplication {

    public static void main(String[] args) {
        SpringApplication.run(TwinApplication.class, args);
    }

    @Bean
    public CommandLineRunner demo(UserRepository repository, PasswordEncoder passwordEncoder) {
        return (args) -> {
            if (repository.count() == 0) {
                User user = new User();
                user.setUsername("admin");
                user.setPassword(passwordEncoder.encode("admin123"));
                user.setName("Administrator");
                user.setEmail("admin@example.com");
                repository.save(user);
                System.out.println("Seeded admin user");
            }
        };
    }
}
