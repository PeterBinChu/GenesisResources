package com.example.genesisresources.controller;

import com.example.genesisresources.dto.CreateUserRequest;
import com.example.genesisresources.dto.UpdateUserRequest;
import com.example.genesisresources.dto.UserResponse;
import com.example.genesisresources.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public UserResponse createUser(@RequestBody CreateUserRequest request) {
        return userService.createUser(request);
    }

    @GetMapping("/{id}")
    public UserResponse getUserById(
            @PathVariable Long id,
            @RequestParam(defaultValue = "false") boolean detail
    ) {
        return userService.getUserById(id, detail);
    }

    @GetMapping
    public List<UserResponse> getAllUsers(
            @RequestParam(defaultValue = "false") boolean detail
    ) {
        return userService.getAllUsers(detail);
    }

    @PutMapping
    public UserResponse updateUser(@RequestBody UpdateUserRequest request) {
        return userService.updateUser(request);
    }

    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
    }
}