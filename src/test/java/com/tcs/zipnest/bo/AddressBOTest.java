package com.tcs.zipnest.bo;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.lang.reflect.Proxy;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.tcs.zipnest.dao.AddressDao;
import com.tcs.zipnest.entity.Address;
import com.tcs.zipnest.exception.BusinessException;

class AddressBOTest {

    private AddressBO bo;

    @BeforeEach
    void setUp() {
        // fake DAO with no database: finds nothing, updates and deletes nothing
        AddressDao dao = (AddressDao) Proxy.newProxyInstance(AddressDao.class.getClassLoader(),
                new Class<?>[] { AddressDao.class }, (proxy, method, args) -> switch (method.getName()) {
                    case "findById" -> Optional.empty();
                    case "update", "deleteById" -> false;
                    default -> null;
                });
        bo = new AddressBO(dao);
    }

    private Address valid() {
        Address e = new Address();
        e.setCustomerId(1L);
        e.setFullName("x");
        e.setMobile("x");
        e.setHouseNo("x");
        e.setStreet("x");
        e.setLatitude(java.math.BigDecimal.ONE);
        e.setLongitude(java.math.BigDecimal.ONE);
        return e;
    }

    @Test
    void addRejectsMissingAddress() {
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(null));
        assertEquals("Address is missing", ex.getMessage());
    }

    @Test
    void addRejectsNullCustomerId() {
        Address e = new Address();
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(e));
        assertEquals("customer_id is required", ex.getMessage());
    }

    @Test
    void addRejectsBlankFullName() {
        Address e = new Address();
        e.setCustomerId(1L);
        e.setFullName(" ");
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(e));
        assertEquals("full_name is required", ex.getMessage());
    }

    @Test
    void addRejectsBlankMobile() {
        Address e = new Address();
        e.setCustomerId(1L);
        e.setFullName("x");
        e.setMobile(" ");
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(e));
        assertEquals("mobile is required", ex.getMessage());
    }

    @Test
    void addRejectsBlankHouseNo() {
        Address e = new Address();
        e.setCustomerId(1L);
        e.setFullName("x");
        e.setMobile("x");
        e.setHouseNo(" ");
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(e));
        assertEquals("house_no is required", ex.getMessage());
    }

    @Test
    void addRejectsBlankStreet() {
        Address e = new Address();
        e.setCustomerId(1L);
        e.setFullName("x");
        e.setMobile("x");
        e.setHouseNo("x");
        e.setStreet(" ");
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(e));
        assertEquals("street is required", ex.getMessage());
    }

    @Test
    void addRejectsNullLatitude() {
        Address e = new Address();
        e.setCustomerId(1L);
        e.setFullName("x");
        e.setMobile("x");
        e.setHouseNo("x");
        e.setStreet("x");
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(e));
        assertEquals("latitude is required", ex.getMessage());
    }

    @Test
    void addRejectsNullLongitude() {
        Address e = new Address();
        e.setCustomerId(1L);
        e.setFullName("x");
        e.setMobile("x");
        e.setHouseNo("x");
        e.setStreet("x");
        e.setLatitude(java.math.BigDecimal.ONE);
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(e));
        assertEquals("longitude is required", ex.getMessage());
    }

    @Test
    void addAcceptsValidAddress() {
        Address e = valid();
        assertDoesNotThrow(() -> bo.add(e));
    }

    @Test
    void getByIdRejectsUnknownId() {
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.getById(99L));
        assertEquals("Address not found: 99", ex.getMessage());
    }

    @Test
    void modifyRejectsUnknownAddress() {
        Address e = valid();
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.modify(e));
        assertEquals("Address not found for update", ex.getMessage());
    }

    @Test
    void removeRejectsUnknownId() {
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.remove(99L));
        assertEquals("Address not found: 99", ex.getMessage());
    }
}
