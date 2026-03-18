package com.community.supportsystem.service;

import com.community.supportsystem.model.User;
import com.community.supportsystem.model.UserRole;
import com.community.supportsystem.model.Location;
import com.community.supportsystem.model.Skill;
import com.community.supportsystem.repository.UserRepository;
import com.community.supportsystem.repository.SkillRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class UserService {
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private SkillRepository skillRepository;
    
    // Create
    public User createUser(User user) {
        // Validate required fields
        if (user.getName() == null || user.getName().trim().isEmpty()) {
            throw new RuntimeException("Name is required");
        }
        
        if (user.getEmail() == null || user.getEmail().trim().isEmpty()) {
            throw new RuntimeException("Email is required");
        }
        
        if (user.getRole() == null) {
            throw new RuntimeException("Role is required (CITIZEN or VOLUNTEER)");
        }
        
        // Validate email uniqueness
        if (userRepository.existsByEmail(user.getEmail())) {
            throw new RuntimeException("User with email " + user.getEmail() + " already exists");
        }
        
        // Validate phone number uniqueness and format
        if (user.getPhoneNumber() == null || !user.getPhoneNumber().matches("^[0-9]{10}$")) {
            throw new RuntimeException("Phone number must be exactly 10 digits");
        }
        
        if (userRepository.existsByPhoneNumber(user.getPhoneNumber())) {
            throw new RuntimeException("User with phone number " + user.getPhoneNumber() + " already exists");
        }
        
        // Location will be handled by JPA automatically
        
        return userRepository.save(user);
    }
    
    // Read
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
    
    public Optional<User> getUserById(Long id) {
        return userRepository.findById(id);
    }
    
    public Optional<User> getUserByEmail(String email) {
        return userRepository.findByEmail(email);
    }
    
    public List<User> getUsersByRole(UserRole role) {
        return userRepository.findByRole(role);
    }
    
    public List<User> getUsersByProvinceCode(String provinceCode) {
        return userRepository.findByLocationProvinceCode(provinceCode);
    }
    
    public List<User> getUsersByProvince(String province) {
        return userRepository.findByLocationProvince(province);
    }
    
    public List<User> getVolunteersByProvince(String province) {
        return userRepository.findVolunteersByProvince(province);
    }
    
    public List<User> getUsersCreatedAfter(LocalDateTime date) {
        return userRepository.findByCreatedAtAfter(date);
    }
    
    public Page<User> getUsersByRoleAndProvince(UserRole role, String province, Pageable pageable) {
        return userRepository.findByRoleAndLocation_Province(role, province, pageable);
    }
    
    public List<User> searchUsersByName(String name) {
        return userRepository.findByNameContainingIgnoreCase(name);
    }
    
    // New location-based queries
    
    public List<User> getUsersByDistrict(String district) {
        return userRepository.findByDistrict(district);
    }
    
    public List<User> getUsersByProvinceAndDistrict(String province, String district) {
        return userRepository.findByProvinceAndDistrict(province, district);
    }
    
    public List<User> getUsersBySector(String sector) {
        return userRepository.findBySector(sector);
    }
    
    public List<User> getUsersByCell(String cell) {
        return userRepository.findByCell(cell);
    }
    
    public List<User> getUsersByVillage(String village) {
        return userRepository.findByVillage(village);
    }
    
    // Update
    public User updateUser(Long id, User userDetails) {
        return userRepository.findById(id)
                .map(user -> {
                    user.setName(userDetails.getName());
                    user.setEmail(userDetails.getEmail());
                    user.setPhoneNumber(userDetails.getPhoneNumber());
                    user.setRole(userDetails.getRole());
                    
                    // Handle location update
                    if (userDetails.getLocation() != null) {
                        user.setLocation(userDetails.getLocation());
                    }
                    
                    user.setProvince(userDetails.getProvince());
                    user.setDistrict(userDetails.getDistrict());
                    user.setSector(userDetails.getSector());
                    user.setCell(userDetails.getCell());
                    user.setVillage(userDetails.getVillage());
                    return userRepository.save(user);
                })
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));
    }
    
    // Delete
    public void deleteUser(Long id) {
        User user = userRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("User not found with id: " + id));
        
        // Check for related data
        if (user.getRequests() != null && !user.getRequests().isEmpty()) {
            throw new RuntimeException("Cannot delete user with existing requests. Please delete requests first.");
        }
        
        if (user.getAssignments() != null && !user.getAssignments().isEmpty()) {
            throw new RuntimeException("Cannot delete user with existing assignments. Please complete assignments first.");
        }
        
        userRepository.deleteById(id);
    }
    
    // Utility methods
    public boolean existsByEmail(String email) {
        return userRepository.existsByEmail(email);
    }
    
    public boolean existsByPhoneNumber(String phoneNumber) {
        return userRepository.existsByPhoneNumber(phoneNumber);
    }
    
    public Optional<User> getUserByPhoneNumber(String phoneNumber) {
        return userRepository.findByPhoneNumber(phoneNumber);
    }
    
    public long countUsersByRole(UserRole role) {
        return userRepository.countByRole(role);
    }
    
    public long getTotalVolunteers() {
        return userRepository.countByRole(UserRole.VOLUNTEER);
    }
    
    public long getTotalCitizens() {
        return userRepository.countByRole(UserRole.CITIZEN);
    }
    
    // Admin methods
    public Page<User> getAllUsersWithPagination(Pageable pageable) {
        return userRepository.findAll(pageable);
    }
    
    public void changeUserRole(Long userId, UserRole role) {
        User user = userRepository.findById(userId)
            .orElseThrow(() -> new RuntimeException("User not found with id: " + userId));
        user.setRole(role);
        userRepository.save(user);
    }
    
    // Skills Management
    public User addSkillToUser(Long userId, Long skillId) {
        User user = userRepository.findById(userId)
            .orElseThrow(() -> new RuntimeException("User not found with id: " + userId));
        
        // Check if user already has this skill
        if (user.getSkills() != null && user.getSkills().stream().anyMatch(s -> s.getSkillId().equals(skillId))) {
            throw new RuntimeException("User already has this skill");
        }
        
        // Find the skill
        Skill skill = skillRepository.findById(skillId)
            .orElseThrow(() -> new RuntimeException("Skill not found with id: " + skillId));
        
        // Initialize skills set if null
        if (user.getSkills() == null) {
            user.setSkills(new HashSet<>());
        }
        
        // Add skill to user
        user.getSkills().add(skill);
        
        return userRepository.save(user);
    }
    
    public User removeSkillFromUser(Long userId, Long skillId) {
        User user = userRepository.findById(userId)
            .orElseThrow(() -> new RuntimeException("User not found with id: " + userId));
        
        if (user.getSkills() == null) {
            throw new RuntimeException("User has no skills to remove");
        }
        
        // Remove skill from user
        boolean removed = user.getSkills().removeIf(skill -> skill.getSkillId().equals(skillId));
        
        if (!removed) {
            throw new RuntimeException("User does not have this skill");
        }
        
        return userRepository.save(user);
    }
}
