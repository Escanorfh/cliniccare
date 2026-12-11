package com.cliniccare.model;

import java.time.LocalDateTime;

public class User {
    private int userId;
    private String username;
    private String passwordHash;
    private String fullName;
    private String role;
    private boolean isActive;
    private LocalDateTime createdAt;

    public User() {}
    public User(int userId, String username, String passwordHash, String fullName, String role, boolean isActive, LocalDateTime createdAt) {
        this.userId = userId; this.username = username; this.passwordHash = passwordHash;
        this.fullName = fullName; this.role = role; this.isActive = isActive; this.createdAt = createdAt;
    }
    public User(String username, String passwordHash, String fullName, String role, boolean isActive) {
        this.username = username; this.passwordHash = passwordHash;
        this.fullName = fullName; this.role = role; this.isActive = isActive;
    }
    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getPasswordHash() { return passwordHash; }
    public void setPasswordHash(String passwordHash) { this.passwordHash = passwordHash; }
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
    public boolean isActive() { return isActive; }
    public void setActive(boolean active) { isActive = active; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    @Override
    public String toString() { return "User{userId=" + userId + ", username='" + username + "', fullName='" + fullName + "', role='" + role + "'}"; }
}
