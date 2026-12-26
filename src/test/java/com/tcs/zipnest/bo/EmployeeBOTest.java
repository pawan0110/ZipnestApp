package com.tcs.zipnest.bo;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.lang.reflect.Proxy;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.tcs.zipnest.dao.EmployeeDao;
import com.tcs.zipnest.entity.Employee;
import com.tcs.zipnest.exception.BusinessException;

class EmployeeBOTest {

    private EmployeeBO bo;

    @BeforeEach
    void setUp() {
        // fake DAO with no database: finds nothing, updates and deletes nothing
        EmployeeDao dao = (EmployeeDao) Proxy.newProxyInstance(EmployeeDao.class.getClassLoader(),
                new Class<?>[] { EmployeeDao.class }, (proxy, method, args) -> switch (method.getName()) {
                    case "findById" -> Optional.empty();
                    case "update", "deleteById" -> false;
                    default -> null;
                });
        bo = new EmployeeBO(dao);
    }

    private Employee valid() {
        Employee e = new Employee();
        e.setUserId(1L);
        e.setEmployeeCode("x");
        e.setRole(com.tcs.zipnest.enums.EmployeeRole.values()[0]);
        e.setDarkStoreId(1L);
        return e;
    }

    @Test
    void addRejectsMissingEmployee() {
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(null));
        assertEquals("Employee is missing", ex.getMessage());
    }

    @Test
    void addRejectsNullUserId() {
        Employee e = new Employee();
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(e));
        assertEquals("user_id is required", ex.getMessage());
    }

    @Test
    void addRejectsBlankEmployeeCode() {
        Employee e = new Employee();
        e.setUserId(1L);
        e.setEmployeeCode(" ");
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(e));
        assertEquals("employee_code is required", ex.getMessage());
    }

    @Test
    void addRejectsNullRole() {
        Employee e = new Employee();
        e.setUserId(1L);
        e.setEmployeeCode("x");
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(e));
        assertEquals("role is required", ex.getMessage());
    }

    @Test
    void addRejectsNullDarkStoreId() {
        Employee e = new Employee();
        e.setUserId(1L);
        e.setEmployeeCode("x");
        e.setRole(com.tcs.zipnest.enums.EmployeeRole.values()[0]);
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(e));
        assertEquals("dark_store_id is required", ex.getMessage());
    }

    @Test
    void addAcceptsValidEmployee() {
        Employee e = valid();
        assertDoesNotThrow(() -> bo.add(e));
    }

    @Test
    void getByIdRejectsUnknownId() {
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.getById(99L));
        assertEquals("Employee not found: 99", ex.getMessage());
    }

    @Test
    void modifyRejectsUnknownEmployee() {
        Employee e = valid();
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.modify(e));
        assertEquals("Employee not found for update", ex.getMessage());
    }

    @Test
    void removeRejectsUnknownId() {
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.remove(99L));
        assertEquals("Employee not found: 99", ex.getMessage());
    }
}
