package com.tcs.zipnest.dto;

import com.tcs.zipnest.enums.EmployeeApprovalStatus;
import com.tcs.zipnest.enums.EmployeeRole;
import java.time.OffsetDateTime;

public record EmployeeDTO(
        Long userId,
        String employeeCode,
        EmployeeRole role,
        Long darkStoreId,
        EmployeeApprovalStatus approvalStatus,
        Long approvedBy,
        OffsetDateTime approvedAt,
        String rejectReason) {
}
