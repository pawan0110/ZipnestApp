package com.tcs.zipnest.bo;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.lang.reflect.Proxy;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.tcs.zipnest.dao.PaymentDao;
import com.tcs.zipnest.entity.Payment;
import com.tcs.zipnest.exception.BusinessException;

class PaymentBOTest {

    private PaymentBO bo;

    @BeforeEach
    void setUp() {
        // fake DAO with no database: finds nothing, updates and deletes nothing
        PaymentDao dao = (PaymentDao) Proxy.newProxyInstance(PaymentDao.class.getClassLoader(),
                new Class<?>[] { PaymentDao.class }, (proxy, method, args) -> switch (method.getName()) {
                    case "findById" -> Optional.empty();
                    case "update", "deleteById" -> false;
                    default -> null;
                });
        bo = new PaymentBO(dao);
    }

    private Payment valid() {
        Payment e = new Payment();
        e.setOrderId(1L);
        e.setMethod(com.tcs.zipnest.enums.PaymentMethod.values()[0]);
        e.setAmountPaise(1L);
        return e;
    }

    @Test
    void addRejectsMissingPayment() {
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(null));
        assertEquals("Payment is missing", ex.getMessage());
    }

    @Test
    void addRejectsNullOrderId() {
        Payment e = new Payment();
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(e));
        assertEquals("order_id is required", ex.getMessage());
    }

    @Test
    void addRejectsNullMethod() {
        Payment e = new Payment();
        e.setOrderId(1L);
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(e));
        assertEquals("method is required", ex.getMessage());
    }

    @Test
    void addRejectsNullAmountPaise() {
        Payment e = new Payment();
        e.setOrderId(1L);
        e.setMethod(com.tcs.zipnest.enums.PaymentMethod.values()[0]);
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(e));
        assertEquals("amount_paise is required", ex.getMessage());
    }

    @Test
    void addAcceptsValidPayment() {
        Payment e = valid();
        assertDoesNotThrow(() -> bo.add(e));
    }

    @Test
    void getByIdRejectsUnknownId() {
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.getById(99L));
        assertEquals("Payment not found: 99", ex.getMessage());
    }

    @Test
    void modifyRejectsUnknownPayment() {
        Payment e = valid();
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.modify(e));
        assertEquals("Payment not found for update", ex.getMessage());
    }

    @Test
    void removeRejectsUnknownId() {
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.remove(99L));
        assertEquals("Payment not found: 99", ex.getMessage());
    }
}
