package com.ideavault.ideavault.service;

import com.ideavault.ideavault.exception.DuplicateEmailException;
import com.ideavault.ideavault.exception.InvalidCredentialsException;
import com.ideavault.ideavault.model.User;
import com.ideavault.ideavault.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.security.crypto.password.PasswordEncoder;

@Service
public class UserService {

    static final String INVALID_CREDENTIALS = "Invalid email or password";

    private final UserRepository userRepository;

    private final PasswordEncoder passwordEncoder;

    public UserService(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder) {

        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // Register a new user
    public User registerUser(User user) {

        if (userRepository.existsByEmail(user.getEmail())) {
            throw new DuplicateEmailException("Email already registered");
        }

        user.setPassword(
                passwordEncoder.encode(user.getPassword())
        );

        user.setRole("STUDENT");

        return userRepository.save(user);
    }

    // Login user
    public User loginUser(String email, String password) {

        // Same error for unknown email and wrong password, so the endpoint
        // cannot be used to discover which emails are registered.
        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new InvalidCredentialsException(INVALID_CREDENTIALS));

        if (!passwordEncoder.matches(
                password,
                user.getPassword())) {

            throw new InvalidCredentialsException(INVALID_CREDENTIALS);
        }

        return user;
    }
}