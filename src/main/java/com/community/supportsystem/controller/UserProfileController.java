package com.community.supportsystem.controller;

import com.community.supportsystem.model.User;
import com.community.supportsystem.model.UserProfile;
import com.community.supportsystem.repository.UserProfileRepository;
import com.community.supportsystem.repository.UserRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/profiles")
@Tag(name = "👤 User Profiles", description = "One-to-One relationship: each user has exactly one profile")
public class UserProfileController {

    @Autowired
    private UserProfileRepository userProfileRepository;

    @Autowired
    private UserRepository userRepository;

    @Operation(summary = "Create user profile", description = "Create a profile for a user (One-to-One relationship)")
    @PostMapping("/user/{userId}")
    public ResponseEntity<?> createProfile(@PathVariable Long userId, @RequestBody UserProfile profile) {
        if (userProfileRepository.existsByUserUserId(userId)) {
            return ResponseEntity.badRequest().body(Map.of("error", "Profile already exists for this user"));
        }
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        profile.setUser(user);
        return ResponseEntity.ok(userProfileRepository.save(profile));
    }

    @Operation(summary = "Get user profile", description = "Retrieve the profile of a specific user")
    @GetMapping("/user/{userId}")
    public ResponseEntity<?> getProfile(@PathVariable Long userId) {
        return userProfileRepository.findByUserUserId(userId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "Update user profile", description = "Update an existing user profile")
    @PutMapping("/user/{userId}")
    public ResponseEntity<?> updateProfile(@PathVariable Long userId, @RequestBody UserProfile profileDetails) {
        return userProfileRepository.findByUserUserId(userId)
                .map(profile -> {
                    profile.setBio(profileDetails.getBio());
                    profile.setAvailability(profileDetails.getAvailability());
                    profile.setProfilePictureUrl(profileDetails.getProfilePictureUrl());
                    return ResponseEntity.ok(userProfileRepository.save(profile));
                })
                .orElse(ResponseEntity.notFound().build());
    }
}
