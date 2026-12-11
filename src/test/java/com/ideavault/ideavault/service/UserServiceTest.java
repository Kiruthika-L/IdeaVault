package com.ideavault.ideavault.service;

import com.ideavault.ideavault.exception.DuplicateEmailException;
import com.ideavault.ideavault.exception.InvalidCredentialsException;
import com.ideavault.ideavault.model.User;
import com.ideavault.ideavault.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class UserServiceTest {

    private UserRepository userRepository;
    private PasswordEncoder passwordEncoder;
    private UserService userService;

    @BeforeEach
    void setUp() {
        userRepository = mock(UserRepository.class);
        passwordEncoder = new BCryptPasswordEncoder();
        userService = new UserService(userRepository, passwordEncoder);
        when(userRepository.save(any(User.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));
    }

    @Test
    void registerHashesPasswordAndAssignsStudentRole() {
        User user = new User(null, "Asha", "asha@example.com",
                "secret123", "Java", null);

        User saved = userService.registerUser(user);

        assertThat(saved.getPassword()).isNotEqualTo("secret123");
        assertThat(passwordEncoder.matches("secret123", saved.getPassword())).isTrue();
        assertThat(saved.getRole()).isEqualTo("STUDENT");
    }

    @Test
    void registerRejectsDuplicateEmail() {
        when(userRepository.existsByEmail("asha@example.com")).thenReturn(true);
        User user = new User(null, "Asha", "asha@example.com",
                "secret123", "Java", null);

        assertThatThrownBy(() -> userService.registerUser(user))
                .isInstanceOf(DuplicateEmailException.class)
                .hasMessage("Email already registered");
        verify(userRepository, never()).save(any());
    }

    @Test
    void loginReturnsUserForCorrectPassword() {
        User stored = new User(1L, "Asha", "asha@example.com",
                passwordEncoder.encode("secret123"), "Java", "STUDENT");
        when(userRepository.findByEmail("asha@example.com"))
                .thenReturn(Optional.of(stored));

        assertThat(userService.loginUser("asha@example.com", "secret123"))
                .isSameAs(stored);
    }

    @Test
    void loginUsesSameErrorForUnknownEmailAndWrongPassword() {
        User stored = new User(1L, "Asha", "asha@example.com",
                passwordEncoder.encode("secret123"), "Java", "STUDENT");
        when(userRepository.findByEmail("asha@example.com"))
                .thenReturn(Optional.of(stored));
        when(userRepository.findByEmail("nobody@example.com"))
                .thenReturn(Optional.empty());

        assertThatThrownBy(() -> userService.loginUser("asha@example.com", "wrong"))
                .isInstanceOf(InvalidCredentialsException.class)
                .hasMessage("Invalid email or password");
        assertThatThrownBy(() -> userService.loginUser("nobody@example.com", "secret123"))
                .isInstanceOf(InvalidCredentialsException.class)
                .hasMessage("Invalid email or password");
    }
}
