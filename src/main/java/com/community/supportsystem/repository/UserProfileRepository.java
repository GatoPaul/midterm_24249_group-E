package com.community.supportsystem.repository;

import com.community.supportsystem.model.UserProfile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserProfileRepository extends JpaRepository<UserProfile, Long> {

    // Find profile by user ID
    Optional<UserProfile> findByUserUserId(Long userId);

    // Check if profile exists for a user
    boolean existsByUserUserId(Long userId);
}
