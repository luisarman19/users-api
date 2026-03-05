package com.luis.usersapi.controller;

import com.luis.usersapi.dto.LoginRequest;
import com.luis.usersapi.model.User;
import com.luis.usersapi.service.UserService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name = "Users API", description = "Operations related to users")
@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @Operation(
        summary = "Get users",
        description = "Returns a list of users with optional sorting or filtering"
    )
    @GetMapping
    public List<User> getUsers(
            @RequestParam(required = false) String sortedBy,
            @RequestParam(required = false) String filter) {

        if (filter != null) {
            return userService.filterUsers(filter);
        }

        return userService.getAllUsers(sortedBy);
    }

    @Operation(summary = "Create a new user")
    @PostMapping
    public User createUser(@Valid @RequestBody User user) {
        return userService.createUser(user);
    }

    @Operation(summary = "Delete user by id")
    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable UUID id) {
        userService.deleteUser(id);
    }

    @Operation(summary = "Update user by id")
    @PatchMapping("/{id}")
    public User updateUser(
            @PathVariable UUID id,
            @RequestBody User user) {

        return userService.updateUser(id, user);
    }

    @Operation(summary = "Login using taxId and password")
    @PostMapping("/login")
    public String login(@RequestBody LoginRequest request) {

        boolean authenticated = userService.login(request);

        if (authenticated) {
            return "Login successful";
        }

        return "Invalid credentials";
    }
}