package com.tcs.zipnest.entity;

import com.tcs.zipnest.enums.UserPreferredLanguage;
import com.tcs.zipnest.enums.UserRole;
import com.tcs.zipnest.enums.UserStatus;
import java.time.OffsetDateTime;

/** Entity for table "users". */
public class User {
    private Long id;
    private String fullName;
    private String email;
    private String mobile;
    private String passwordHash;
    private UserRole role;
    private UserStatus status;
    private UserPreferredLanguage preferredLanguage;
    private Short failedLogins;
    private OffsetDateTime lockedUntil;
    private OffsetDateTime lastLoginAt;
    private OffsetDateTime createdAt;
    private OffsetDateTime updatedAt;

    public User() {}

    public Long getId() { return id; }
    public void setId(Long value) { this.id = value; }
    public String getFullName() { return fullName; }
    public void setFullName(String value) { this.fullName = value; }
    public String getEmail() { return email; }
    public void setEmail(String value) { this.email = value; }
    public String getMobile() { return mobile; }
    public void setMobile(String value) { this.mobile = value; }
    public String getPasswordHash() { return passwordHash; }
    public void setPasswordHash(String value) { this.passwordHash = value; }
    public UserRole getRole() { return role; }
    public void setRole(UserRole value) { this.role = value; }
    public UserStatus getStatus() { return status; }
    public void setStatus(UserStatus value) { this.status = value; }
    public UserPreferredLanguage getPreferredLanguage() { return preferredLanguage; }
    public void setPreferredLanguage(UserPreferredLanguage value) { this.preferredLanguage = value; }
    public Short getFailedLogins() { return failedLogins; }
    public void setFailedLogins(Short value) { this.failedLogins = value; }
    public OffsetDateTime getLockedUntil() { return lockedUntil; }
    public void setLockedUntil(OffsetDateTime value) { this.lockedUntil = value; }
    public OffsetDateTime getLastLoginAt() { return lastLoginAt; }
    public void setLastLoginAt(OffsetDateTime value) { this.lastLoginAt = value; }
    public OffsetDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(OffsetDateTime value) { this.createdAt = value; }
    public OffsetDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(OffsetDateTime value) { this.updatedAt = value; }

    @Override
    public String toString() {
        return "User{id=" + id + "}";
    }
}
