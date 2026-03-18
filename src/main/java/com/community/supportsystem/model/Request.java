package com.community.supportsystem.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "requests")
public class Request {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long requestId;
    
    @Column(nullable = false)
    private String title;
    
    @Column(nullable = false, length = 1000)
    private String description;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private RequestStatus status;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private UrgencyLevel urgencyLevel;
    
    @Column(nullable = false)
    private String category;
    
    @Column(nullable = false)
    private LocalDateTime createdAt;
    
    private LocalDateTime updatedAt;
    
    // Many-to-One: Many requests belong to one requester (citizen)
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "requester_id", nullable = false)
    @JsonIgnoreProperties({"requests", "assignments", "notifications", "password", "emailVerificationToken", "passwordResetToken", "twoFactorSecret", "twoFactorBackupCodes"})
    private User requester;
    
    // Additional citizen reference for backward compatibility
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "citizen_id", nullable = false)
    @JsonIgnoreProperties({"requests", "assignments", "notifications", "password", "emailVerificationToken", "passwordResetToken", "twoFactorSecret", "twoFactorBackupCodes"})
    private User citizen;
    
    // Many-to-One: Many requests belong to one skill
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "skill_id", nullable = false)
    private Skill skill;
    
    // One-to-Many: One request can have many assignments (history)
    @OneToMany(mappedBy = "request", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonIgnore
    private List<Assignment> assignments;
    

    
    // Constructors
    public Request() {
        this.createdAt = LocalDateTime.now();
        this.status = RequestStatus.OPEN;
        this.urgencyLevel = UrgencyLevel.MEDIUM;
    }
    
    public Request(String title, String description, User requester, Skill skill) {
        this.title = title;
        this.description = description;
        this.requester = requester;
        this.citizen = requester; // Set both fields to the same user
        this.skill = skill;
        this.createdAt = LocalDateTime.now();
        this.status = RequestStatus.OPEN;
        this.urgencyLevel = UrgencyLevel.MEDIUM;
    }
    
    // Getters and Setters
    public Long getRequestId() { return requestId; }
    public void setRequestId(Long requestId) { this.requestId = requestId; }
    
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public RequestStatus getStatus() { return status; }
    public void setStatus(RequestStatus status) { 
        this.status = status;
        this.updatedAt = LocalDateTime.now();
    }
    
    public UrgencyLevel getUrgencyLevel() { return urgencyLevel; }
    public void setUrgencyLevel(UrgencyLevel urgencyLevel) { this.urgencyLevel = urgencyLevel; }
    
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
    
    public User getRequester() { return requester; }
    public void setRequester(User requester) { 
        this.requester = requester;
        this.citizen = requester; // Keep both fields in sync
    }
    
    // Alias method for backward compatibility
    public User getCitizen() { return citizen; }
    public void setCitizen(User citizen) { 
        this.citizen = citizen;
        this.requester = citizen; // Keep both fields in sync
    }
    
    public Skill getSkill() { return skill; }
    public void setSkill(Skill skill) { this.skill = skill; }
    
    public List<Assignment> getAssignments() { return assignments; }
    public void setAssignments(List<Assignment> assignments) { this.assignments = assignments; }
}
