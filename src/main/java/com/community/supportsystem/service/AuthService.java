package com.community.supportsystem.service;

import com.community.supportsystem.dto.AuthResponse;
import com.community.supportsystem.dto.LoginRequest;
import com.community.supportsystem.dto.RegisterRequest;
import com.community.supportsystem.model.User;
import com.community.supportsystem.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class AuthService {
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private SkillService skillService;
    
    public AuthResponse register(RegisterRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already registered");
        }
        
        if (userRepository.existsByPhoneNumber(request.getPhoneNumber())) {
            throw new RuntimeException("Phone number already registered");
        }
        
        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPhoneNumber(request.getPhoneNumber());
        user.setPassword(request.getPassword());
        user.setRole(request.getRole());
        user.setProvince(request.getProvince());
        user.setDistrict(request.getDistrict());
        user.setSector(request.getSector());
        user.setCell(request.getCell());
        user.setVillage(request.getVillage());
        
        if (request.getSkills() != null && !request.getSkills().isEmpty()) {
            java.util.Set<com.community.supportsystem.model.Skill> userSkills = new java.util.HashSet<>();
            for (RegisterRequest.SkillRequest skillRequest : request.getSkills()) {
                Optional<com.community.supportsystem.model.Skill> skill = skillService.getSkillById(skillRequest.getSkillId());
                skill.ifPresent(userSkills::add);
            }
            user.setSkills(userSkills);
        }
        
        user = userRepository.save(user);
        return new AuthResponse("Registration successful", user);
    }
    
    public AuthResponse login(LoginRequest request) {
        Optional<User> userOpt = userRepository.findByEmail(request.getEmail());
        if (userOpt.isEmpty()) {
            throw new RuntimeException("Invalid credentials");
        }
        
        User user = userOpt.get();
        
        if (!request.getPassword().equals(user.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }
        
        user.setLastLoginAt(LocalDateTime.now());
        userRepository.save(user);
        
        return new AuthResponse("Login successful", user);
    }
}
