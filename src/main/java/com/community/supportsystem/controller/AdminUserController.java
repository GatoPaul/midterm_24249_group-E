package com.community.supportsystem.controller;

import com.community.supportsystem.model.User;
import com.community.supportsystem.repository.UserRepository;
import com.community.supportsystem.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.responses.ApiResponse;

import java.util.Map;

@RestController
@RequestMapping("/api/admin")
@Tag(name = "🔑 Admin", description = "Administrative endpoints for user management")
public class AdminUserController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private UserService userService;

    @Operation(summary = "Delete User", description = "Delete a user account")
    @ApiResponse(responseCode = "200", description = "User deleted successfully")
    @DeleteMapping("/users/{userId}")
    public ResponseEntity<?> deleteUser(@PathVariable Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        userRepository.delete(user);
        
        return ResponseEntity.ok(Map.of(
            "message", "User deleted successfully",
            "userId", userId
        ));
    }
}
