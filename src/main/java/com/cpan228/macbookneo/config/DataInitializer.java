package com.cpan228.macbookneo.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.cpan228.macbookneo.entity.Role;
import com.cpan228.macbookneo.entity.User;
import com.cpan228.macbookneo.repository.UserRepository;

@Component
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder) {

        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {

        createOrUpdateUser(
                "admin",
                "admin@macbookneo.com",
                "Admin123!",
                Role.ADMIN
        );

        createOrUpdateUser(
                "staff",
                "staff@macbookneo.com",
                "Staff123!",
                Role.STAFF
        );
    }

    private void createOrUpdateUser(
            String username,
            String email,
            String password,
            Role role) {

        User user = userRepository
                .findByUsername(username)
                .orElse(new User());

        user.setUsername(username);
        user.setEmail(email);
        user.setPassword(
                passwordEncoder.encode(password)
        );
        user.setRole(role);
        user.setEnabled(true);

        userRepository.save(user);
    }
}