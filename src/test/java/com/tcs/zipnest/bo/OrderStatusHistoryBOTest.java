package com.tcs.zipnest.bo;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.lang.reflect.Proxy;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.tcs.zipnest.dao.OrderStatusHistoryDao;
import com.tcs.zipnest.entity.OrderStatusHistory;
import com.tcs.zipnest.exception.BusinessException;

class OrderStatusHistoryBOTest {

    private OrderStatusHistoryBO bo;

    @BeforeEach
    void setUp() {
        // fake DAO with no database: finds nothing, updates and deletes nothing
        OrderStatusHistoryDao dao = (OrderStatusHistoryDao) Proxy.newProxyInstance(OrderStatusHistoryDao.class.getClassLoader(),
                new Class<?>[] { OrderStatusHistoryDao.class }, (proxy, method, args) -> switch (method.getName()) {
                    case "findById" -> Optional.empty();
                    case "update", "deleteById" -> false;
                    default -> null;
                });
        bo = new OrderStatusHistoryBO(dao);
    }

    private OrderStatusHistory valid() {
        OrderStatusHistory e = new OrderStatusHistory();
        e.setOrderId(1L);
        e.setStatus("x");
        return e;
    }

    @Test
    void addRejectsMissingOrderStatusHistory() {
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(null));
        assertEquals("OrderStatusHistory is missing", ex.getMessage());
    }

    @Test
    void addRejectsNullOrderId() {
        OrderStatusHistory e = new OrderStatusHistory();
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(e));
        assertEquals("order_id is required", ex.getMessage());
    }

    @Test
    void addRejectsBlankStatus() {
        OrderStatusHistory e = new OrderStatusHistory();
        e.setOrderId(1L);
        e.setStatus(" ");
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(e));
        assertEquals("status is required", ex.getMessage());
    }

    @Test
    void addAcceptsValidOrderStatusHistory() {
        OrderStatusHistory e = valid();
        assertDoesNotThrow(() -> bo.add(e));
    }

    @Test
    void getByIdRejectsUnknownId() {
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.getById(99L));
        assertEquals("OrderStatusHistory not found: 99", ex.getMessage());
    }

    @Test
    void modifyRejectsUnknownOrderStatusHistory() {
        OrderStatusHistory e = valid();
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.modify(e));
        assertEquals("OrderStatusHistory not found for update", ex.getMessage());
    }

    @Test
    void removeRejectsUnknownId() {
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.remove(99L));
        assertEquals("OrderStatusHistory not found: 99", ex.getMessage());
    }
}
