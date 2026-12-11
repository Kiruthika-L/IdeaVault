package com.ideavault.ideavault.controller;

import com.ideavault.ideavault.dto.LoginRequest;
import com.ideavault.ideavault.model.User;
import com.ideavault.ideavault.service.UserService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public User registerUser(@Valid @RequestBody User user) {
        return userService.registerUser(user);
    }

    @PostMapping("/login")
    public User loginUser(@Valid @RequestBody LoginRequest request) {
        return userService.loginUser(
                request.email(),
                request.password()
        );
    }
}