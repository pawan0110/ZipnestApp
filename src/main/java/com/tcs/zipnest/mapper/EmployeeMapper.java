package com.tcs.zipnest.mapper;

import com.tcs.zipnest.dto.EmployeeDTO;
import com.tcs.zipnest.entity.Employee;

public class EmployeeMapper {

    public static EmployeeDTO toDto(Employee e) {
        return new EmployeeDTO(
                e.getUserId(),
                e.getEmployeeCode(),
                e.getRole(),
                e.getDarkStoreId(),
                e.getApprovalStatus(),
                e.getApprovedBy(),
                e.getApprovedAt(),
                e.getRejectReason());
    }

    public static Employee toEntity(EmployeeDTO d) {
        Employee e = new Employee();
        e.setUserId(d.userId());
        e.setEmployeeCode(d.employeeCode());
        e.setRole(d.role());
        e.setDarkStoreId(d.darkStoreId());
        e.setApprovalStatus(d.approvalStatus());
        e.setApprovedBy(d.approvedBy());
        e.setApprovedAt(d.approvedAt());
        e.setRejectReason(d.rejectReason());
        return e;
    }
}
