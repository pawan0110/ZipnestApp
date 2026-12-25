package com.tcs.zipnest.bo;

import java.util.List;
import com.tcs.zipnest.dao.AdminDao;
import com.tcs.zipnest.entity.Admin;
import com.tcs.zipnest.exception.BusinessException;

/** Business rules for "admin". Check the data here, then call the DAO. */
public class AdminBO {
    private final AdminDao dao;

    public AdminBO(AdminDao dao) {
        this.dao = dao;
    }

    public Admin add(Admin e) {
        validate(e);
        return dao.insert(e);
    }

    public Admin getById(Long id) {
        return dao.findById(id)
                .orElseThrow(() -> new BusinessException("Admin not found: " + id));
    }

    public List<Admin> getAll() {
        return dao.findAll();
    }

    public void modify(Admin e) {
        validate(e);
        if (!dao.update(e)) {
            throw new BusinessException("Admin not found for update");
        }
    }

    public void remove(Long id) {
        if (!dao.deleteById(id)) {
            throw new BusinessException("Admin not found: " + id);
        }
    }

    private void validate(Admin e) {
        if (e == null) {
            throw new BusinessException("Admin is missing");
        }
        if (e.getUserId() == null) {
            throw new BusinessException("user_id is required");
        }
        if (e.getAdminCode() == null || e.getAdminCode().isBlank()) {
            throw new BusinessException("admin_code is required");
        }
    }
}
