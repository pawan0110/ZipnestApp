package com.tcs.zipnest.bo;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.lang.reflect.Proxy;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.tcs.zipnest.dao.CustomerDao;
import com.tcs.zipnest.entity.Customer;
import com.tcs.zipnest.exception.BusinessException;

class CustomerBOTest {

    private CustomerBO bo;

    @BeforeEach
    void setUp() {
        // fake DAO with no database: finds nothing, updates and deletes nothing
        CustomerDao dao = (CustomerDao) Proxy.newProxyInstance(CustomerDao.class.getClassLoader(),
                new Class<?>[] { CustomerDao.class }, (proxy, method, args) -> switch (method.getName()) {
                    case "findById" -> Optional.empty();
                    case "update", "deleteById" -> false;
                    default -> null;
                });
        bo = new CustomerBO(dao);
    }

    private Customer valid() {
        Customer e = new Customer();
        e.setUserId(1L);
        return e;
    }

    @Test
    void addRejectsMissingCustomer() {
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(null));
        assertEquals("Customer is missing", ex.getMessage());
    }

    @Test
    void addRejectsNullUserId() {
        Customer e = new Customer();
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(e));
        assertEquals("user_id is required", ex.getMessage());
    }

    @Test
    void addAcceptsValidCustomer() {
        Customer e = valid();
        assertDoesNotThrow(() -> bo.add(e));
    }

    @Test
    void getByIdRejectsUnknownId() {
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.getById(99L));
        assertEquals("Customer not found: 99", ex.getMessage());
    }

    @Test
    void modifyRejectsUnknownCustomer() {
        Customer e = valid();
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.modify(e));
        assertEquals("Customer not found for update", ex.getMessage());
    }

    @Test
    void removeRejectsUnknownId() {
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.remove(99L));
        assertEquals("Customer not found: 99", ex.getMessage());
    }
}
