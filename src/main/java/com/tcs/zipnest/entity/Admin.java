package com.tcs.zipnest.entity;

/** Entity for table "admin". */
public class Admin {
    private Long userId;
    private String adminCode;
    private String designation;
    private String officePhone;

    public Admin() {}

    public Long getUserId() { return userId; }
    public void setUserId(Long value) { this.userId = value; }
    public String getAdminCode() { return adminCode; }
    public void setAdminCode(String value) { this.adminCode = value; }
    public String getDesignation() { return designation; }
    public void setDesignation(String value) { this.designation = value; }
    public String getOfficePhone() { return officePhone; }
    public void setOfficePhone(String value) { this.officePhone = value; }

    @Override
    public String toString() {
        return "Admin{userId=" + userId + "}";
    }
}
