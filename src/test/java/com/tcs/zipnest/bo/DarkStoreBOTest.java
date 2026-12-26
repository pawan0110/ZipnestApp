package com.tcs.zipnest.bo;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.lang.reflect.Proxy;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.tcs.zipnest.dao.DarkStoreDao;
import com.tcs.zipnest.entity.DarkStore;
import com.tcs.zipnest.exception.BusinessException;

class DarkStoreBOTest {

    private DarkStoreBO bo;

    @BeforeEach
    void setUp() {
        // fake DAO with no database: finds nothing, updates and deletes nothing
        DarkStoreDao dao = (DarkStoreDao) Proxy.newProxyInstance(DarkStoreDao.class.getClassLoader(),
                new Class<?>[] { DarkStoreDao.class }, (proxy, method, args) -> switch (method.getName()) {
                    case "findById" -> Optional.empty();
                    case "update", "deleteById" -> false;
                    default -> null;
                });
        bo = new DarkStoreBO(dao);
    }

    private DarkStore valid() {
        DarkStore e = new DarkStore();
        e.setCode("x");
        e.setName("x");
        e.setAdminId(1L);
        e.setAddressLine("x");
        e.setCity("x");
        e.setLatitude(java.math.BigDecimal.ONE);
        e.setLongitude(java.math.BigDecimal.ONE);
        return e;
    }

    @Test
    void addRejectsMissingDarkStore() {
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(null));
        assertEquals("DarkStore is missing", ex.getMessage());
    }

    @Test
    void addRejectsBlankCode() {
        DarkStore e = new DarkStore();
        e.setCode(" ");
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(e));
        assertEquals("code is required", ex.getMessage());
    }

    @Test
    void addRejectsBlankName() {
        DarkStore e = new DarkStore();
        e.setCode("x");
        e.setName(" ");
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(e));
        assertEquals("name is required", ex.getMessage());
    }

    @Test
    void addRejectsNullAdminId() {
        DarkStore e = new DarkStore();
        e.setCode("x");
        e.setName("x");
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(e));
        assertEquals("admin_id is required", ex.getMessage());
    }

    @Test
    void addRejectsBlankAddressLine() {
        DarkStore e = new DarkStore();
        e.setCode("x");
        e.setName("x");
        e.setAdminId(1L);
        e.setAddressLine(" ");
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(e));
        assertEquals("address_line is required", ex.getMessage());
    }

    @Test
    void addRejectsBlankCity() {
        DarkStore e = new DarkStore();
        e.setCode("x");
        e.setName("x");
        e.setAdminId(1L);
        e.setAddressLine("x");
        e.setCity(" ");
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(e));
        assertEquals("city is required", ex.getMessage());
    }

    @Test
    void addRejectsNullLatitude() {
        DarkStore e = new DarkStore();
        e.setCode("x");
        e.setName("x");
        e.setAdminId(1L);
        e.setAddressLine("x");
        e.setCity("x");
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(e));
        assertEquals("latitude is required", ex.getMessage());
    }

    @Test
    void addRejectsNullLongitude() {
        DarkStore e = new DarkStore();
        e.setCode("x");
        e.setName("x");
        e.setAdminId(1L);
        e.setAddressLine("x");
        e.setCity("x");
        e.setLatitude(java.math.BigDecimal.ONE);
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(e));
        assertEquals("longitude is required", ex.getMessage());
    }

    @Test
    void addAcceptsValidDarkStore() {
        DarkStore e = valid();
        assertDoesNotThrow(() -> bo.add(e));
    }

    @Test
    void getByIdRejectsUnknownId() {
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.getById(99L));
        assertEquals("DarkStore not found: 99", ex.getMessage());
    }

    @Test
    void modifyRejectsUnknownDarkStore() {
        DarkStore e = valid();
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.modify(e));
        assertEquals("DarkStore not found for update", ex.getMessage());
    }

    @Test
    void removeRejectsUnknownId() {
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.remove(99L));
        assertEquals("DarkStore not found: 99", ex.getMessage());
    }
}
