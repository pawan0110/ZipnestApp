package com.tcs.zipnest.bo;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.lang.reflect.Proxy;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.tcs.zipnest.dao.UserDao;
import com.tcs.zipnest.entity.User;
import com.tcs.zipnest.exception.BusinessException;

class UserBOTest {

    private UserBO bo;

    @BeforeEach
    void setUp() {
        // fake DAO with no database: finds nothing, updates and deletes nothing
        UserDao dao = (UserDao) Proxy.newProxyInstance(UserDao.class.getClassLoader(),
                new Class<?>[] { UserDao.class }, (proxy, method, args) -> switch (method.getName()) {
                    case "findById" -> Optional.empty();
                    case "update", "deleteById" -> false;
                    default -> null;
                });
        bo = new UserBO(dao);
    }

    private User valid() {
        User e = new User();
        e.setFullName("x");
        e.setEmail("x");
        e.setMobile("x");
        e.setPasswordHash("x");
        e.setRole(com.tcs.zipnest.enums.UserRole.values()[0]);
        return e;
    }

    @Test
    void addRejectsMissingUser() {
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(null));
        assertEquals("User is missing", ex.getMessage());
    }

    @Test
    void addRejectsBlankName() {
        User e = new User();
        e.setFullName(" ");
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(e));
        assertEquals("full_name is required", ex.getMessage());
    }

    @Test
    void addRejectsBlankEmail() {
        User e = new User();
        e.setFullName("x");
        e.setEmail(" ");
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(e));
        assertEquals("email is required", ex.getMessage());
    }

    @Test
    void addRejectsBlankMobile() {
        User e = new User();
        e.setFullName("x");
        e.setEmail("x");
        e.setMobile(" ");
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(e));
        assertEquals("mobile is required", ex.getMessage());
    }

    @Test
    void addRejectsBlankPasswordHash() {
        User e = new User();
        e.setFullName("x");
        e.setEmail("x");
        e.setMobile("x");
        e.setPasswordHash(" ");
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(e));
        assertEquals("password_hash is required", ex.getMessage());
    }

    @Test
    void addRejectsNullRole() {
        User e = new User();
        e.setFullName("x");
        e.setEmail("x");
        e.setMobile("x");
        e.setPasswordHash("x");
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(e));
        assertEquals("role is required", ex.getMessage());
    }

    @Test
    void addAcceptsValidUser() {
        User e = valid();
        assertDoesNotThrow(() -> bo.add(e));
    }

    @Test
    void getByIdRejectsUnknownId() {
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.getById(99L));
        assertEquals("User not found: 99", ex.getMessage());
    }

    @Test
    void modifyRejectsUnknownUser() {
        User e = valid();
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.modify(e));
        assertEquals("User not found for update", ex.getMessage());
    }

    @Test
    void removeRejectsUnknownId() {
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.remove(99L));
        assertEquals("User not found: 99", ex.getMessage());
    }
}
