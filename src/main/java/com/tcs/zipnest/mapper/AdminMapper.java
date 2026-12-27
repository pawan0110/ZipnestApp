package com.tcs.zipnest.mapper;

import com.tcs.zipnest.dto.AdminDTO;
import com.tcs.zipnest.entity.Admin;

public class AdminMapper {

    public static AdminDTO toDto(Admin e) {
        return new AdminDTO(
                e.getUserId(),
                e.getAdminCode(),
                e.getDesignation(),
                e.getOfficePhone());
    }

    public static Admin toEntity(AdminDTO d) {
        Admin e = new Admin();
        e.setUserId(d.userId());
        e.setAdminCode(d.adminCode());
        e.setDesignation(d.designation());
        e.setOfficePhone(d.officePhone());
        return e;
    }
}
