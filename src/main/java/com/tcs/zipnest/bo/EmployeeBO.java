package com.tcs.zipnest.bo;

import java.util.List;
import com.tcs.zipnest.dao.EmployeeDao;
import com.tcs.zipnest.entity.Employee;
import com.tcs.zipnest.exception.BusinessException;

/** Business rules for "employee". Check the data here, then call the DAO. */
public class EmployeeBO {
    private final EmployeeDao dao;

    public EmployeeBO(EmployeeDao dao) {
        this.dao = dao;
    }

    public Employee add(Employee e) {
        validate(e);
        return dao.insert(e);
    }

    public Employee getById(Long id) {
        return dao.findById(id)
                .orElseThrow(() -> new BusinessException("Employee not found: " + id));
    }

    public List<Employee> getAll() {
        return dao.findAll();
    }

    public void modify(Employee e) {
        validate(e);
        if (!dao.update(e)) {
            throw new BusinessException("Employee not found for update");
        }
    }

    public void remove(Long id) {
        if (!dao.deleteById(id)) {
            throw new BusinessException("Employee not found: " + id);
        }
    }

    private void validate(Employee e) {
        if (e == null) {
            throw new BusinessException("Employee is missing");
        }
        if (e.getUserId() == null) {
            throw new BusinessException("user_id is required");
        }
        if (e.getEmployeeCode() == null || e.getEmployeeCode().isBlank()) {
            throw new BusinessException("employee_code is required");
        }
        if (e.getRole() == null) {
            throw new BusinessException("role is required");
        }
        if (e.getDarkStoreId() == null) {
            throw new BusinessException("dark_store_id is required");
        }
    }
}
