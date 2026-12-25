package com.tcs.zipnest.entity;

import com.tcs.zipnest.enums.EmployeeApprovalStatus;
import com.tcs.zipnest.enums.EmployeeRole;
import java.time.OffsetDateTime;

/** Entity for table "employee". */
public class Employee {
    private Long userId;
    private String employeeCode;
    private EmployeeRole role;
    private Long darkStoreId;
    private EmployeeApprovalStatus approvalStatus;
    private Long approvedBy;
    private OffsetDateTime approvedAt;
    private String rejectReason;

    public Employee() {}

    public Long getUserId() { return userId; }
    public void setUserId(Long value) { this.userId = value; }
    public String getEmployeeCode() { return employeeCode; }
    public void setEmployeeCode(String value) { this.employeeCode = value; }
    public EmployeeRole getRole() { return role; }
    public void setRole(EmployeeRole value) { this.role = value; }
    public Long getDarkStoreId() { return darkStoreId; }
    public void setDarkStoreId(Long value) { this.darkStoreId = value; }
    public EmployeeApprovalStatus getApprovalStatus() { return approvalStatus; }
    public void setApprovalStatus(EmployeeApprovalStatus value) { this.approvalStatus = value; }
    public Long getApprovedBy() { return approvedBy; }
    public void setApprovedBy(Long value) { this.approvedBy = value; }
    public OffsetDateTime getApprovedAt() { return approvedAt; }
    public void setApprovedAt(OffsetDateTime value) { this.approvedAt = value; }
    public String getRejectReason() { return rejectReason; }
    public void setRejectReason(String value) { this.rejectReason = value; }

    @Override
    public String toString() {
        return "Employee{userId=" + userId + "}";
    }
}
