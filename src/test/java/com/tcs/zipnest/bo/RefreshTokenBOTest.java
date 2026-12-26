package com.tcs.zipnest.bo;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.lang.reflect.Proxy;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.tcs.zipnest.dao.RefreshTokenDao;
import com.tcs.zipnest.entity.RefreshToken;
import com.tcs.zipnest.exception.BusinessException;

class RefreshTokenBOTest {

    private RefreshTokenBO bo;

    @BeforeEach
    void setUp() {
        // fake DAO with no database: finds nothing, updates and deletes nothing
        RefreshTokenDao dao = (RefreshTokenDao) Proxy.newProxyInstance(RefreshTokenDao.class.getClassLoader(),
                new Class<?>[] { RefreshTokenDao.class }, (proxy, method, args) -> switch (method.getName()) {
                    case "findById" -> Optional.empty();
                    case "update", "deleteById" -> false;
                    default -> null;
                });
        bo = new RefreshTokenBO(dao);
    }

    private RefreshToken valid() {
        RefreshToken e = new RefreshToken();
        e.setUserId(1L);
        e.setTokenHash("x");
        e.setExpiresAt(java.time.OffsetDateTime.now());
        return e;
    }

    @Test
    void addRejectsMissingRefreshToken() {
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(null));
        assertEquals("RefreshToken is missing", ex.getMessage());
    }

    @Test
    void addRejectsNullUserId() {
        RefreshToken e = new RefreshToken();
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(e));
        assertEquals("user_id is required", ex.getMessage());
    }

    @Test
    void addRejectsBlankTokenHash() {
        RefreshToken e = new RefreshToken();
        e.setUserId(1L);
        e.setTokenHash(" ");
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(e));
        assertEquals("token_hash is required", ex.getMessage());
    }

    @Test
    void addRejectsNullExpiresAt() {
        RefreshToken e = new RefreshToken();
        e.setUserId(1L);
        e.setTokenHash("x");
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(e));
        assertEquals("expires_at is required", ex.getMessage());
    }

    @Test
    void addAcceptsValidRefreshToken() {
        RefreshToken e = valid();
        assertDoesNotThrow(() -> bo.add(e));
    }

    @Test
    void getByIdRejectsUnknownId() {
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.getById(99L));
        assertEquals("RefreshToken not found: 99", ex.getMessage());
    }

    @Test
    void modifyRejectsUnknownRefreshToken() {
        RefreshToken e = valid();
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.modify(e));
        assertEquals("RefreshToken not found for update", ex.getMessage());
    }

    @Test
    void removeRejectsUnknownId() {
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.remove(99L));
        assertEquals("RefreshToken not found: 99", ex.getMessage());
    }
}
