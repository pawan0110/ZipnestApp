package com.tcs.zipnest.bo;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.lang.reflect.Proxy;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.tcs.zipnest.dao.RefundDao;
import com.tcs.zipnest.entity.Refund;
import com.tcs.zipnest.exception.BusinessException;

class RefundBOTest {

    private RefundBO bo;

    @BeforeEach
    void setUp() {
        // fake DAO with no database: finds nothing, updates and deletes nothing
        RefundDao dao = (RefundDao) Proxy.newProxyInstance(RefundDao.class.getClassLoader(),
                new Class<?>[] { RefundDao.class }, (proxy, method, args) -> switch (method.getName()) {
                    case "findById" -> Optional.empty();
                    case "update", "deleteById" -> false;
                    default -> null;
                });
        bo = new RefundBO(dao);
    }

    private Refund valid() {
        Refund e = new Refund();
        e.setPaymentId(1L);
        e.setAmountPaise(1L);
        return e;
    }

    @Test
    void addRejectsMissingRefund() {
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(null));
        assertEquals("Refund is missing", ex.getMessage());
    }

    @Test
    void addRejectsNullPaymentId() {
        Refund e = new Refund();
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(e));
        assertEquals("payment_id is required", ex.getMessage());
    }

    @Test
    void addRejectsNullAmountPaise() {
        Refund e = new Refund();
        e.setPaymentId(1L);
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(e));
        assertEquals("amount_paise is required", ex.getMessage());
    }

    @Test
    void addAcceptsValidRefund() {
        Refund e = valid();
        assertDoesNotThrow(() -> bo.add(e));
    }

    @Test
    void getByIdRejectsUnknownId() {
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.getById(99L));
        assertEquals("Refund not found: 99", ex.getMessage());
    }

    @Test
    void modifyRejectsUnknownRefund() {
        Refund e = valid();
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.modify(e));
        assertEquals("Refund not found for update", ex.getMessage());
    }

    @Test
    void removeRejectsUnknownId() {
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.remove(99L));
        assertEquals("Refund not found: 99", ex.getMessage());
    }
}
