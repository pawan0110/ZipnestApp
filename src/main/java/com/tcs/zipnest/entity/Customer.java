package com.tcs.zipnest.entity;

import com.tcs.zipnest.enums.CustomerGender;
import java.time.LocalDate;

/** Entity for table "customer". */
public class Customer {
    private Long userId;
    private LocalDate dateOfBirth;
    private CustomerGender gender;
    private String profilePhotoUrl;

    public Customer() {}

    public Long getUserId() { return userId; }
    public void setUserId(Long value) { this.userId = value; }
    public LocalDate getDateOfBirth() { return dateOfBirth; }
    public void setDateOfBirth(LocalDate value) { this.dateOfBirth = value; }
    public CustomerGender getGender() { return gender; }
    public void setGender(CustomerGender value) { this.gender = value; }
    public String getProfilePhotoUrl() { return profilePhotoUrl; }
    public void setProfilePhotoUrl(String value) { this.profilePhotoUrl = value; }

    @Override
    public String toString() {
        return "Customer{userId=" + userId + "}";
    }
}
