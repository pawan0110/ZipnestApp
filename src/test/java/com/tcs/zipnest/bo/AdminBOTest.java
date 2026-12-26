package com.tcs.zipnest.bo;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.lang.reflect.Proxy;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.tcs.zipnest.dao.AdminDao;
import com.tcs.zipnest.entity.Admin;
import com.tcs.zipnest.exception.BusinessException;

class AdminBOTest {

    private AdminBO bo;

    @BeforeEach
    void setUp() {
        // fake DAO with no database: finds nothing, updates and deletes nothing
        AdminDao dao = (AdminDao) Proxy.newProxyInstance(AdminDao.class.getClassLoader(),
                new Class<?>[] { AdminDao.class }, (proxy, method, args) -> switch (method.getName()) {
                    case "findById" -> Optional.empty();
                    case "update", "deleteById" -> false;
                    default -> null;
                });
        bo = new AdminBO(dao);
    }

    private Admin valid() {
        Admin e = new Admin();
        e.setUserId(1L);
        e.setAdminCode("x");
        return e;
    }

    @Test
    void addRejectsMissingAdmin() {
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(null));
        assertEquals("Admin is missing", ex.getMessage());
    }

    @Test
    void addRejectsNullUserId() {
        Admin e = new Admin();
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(e));
        assertEquals("user_id is required", ex.getMessage());
    }

    @Test
    void addRejectsBlankAdminCode() {
        Admin e = new Admin();
        e.setUserId(1L);
        e.setAdminCode(" ");
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(e));
        assertEquals("admin_code is required", ex.getMessage());
    }

    @Test
    void addAcceptsValidAdmin() {
        Admin e = valid();
        assertDoesNotThrow(() -> bo.add(e));
    }

    @Test
    void getByIdRejectsUnknownId() {
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.getById(99L));
        assertEquals("Admin not found: 99", ex.getMessage());
    }

    @Test
    void modifyRejectsUnknownAdmin() {
        Admin e = valid();
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.modify(e));
        assertEquals("Admin not found for update", ex.getMessage());
    }

    @Test
    void removeRejectsUnknownId() {
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.remove(99L));
        assertEquals("Admin not found: 99", ex.getMessage());
    }
}
