package com.tcs.zipnest.bo;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.lang.reflect.Proxy;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.tcs.zipnest.dao.OrderItemDao;
import com.tcs.zipnest.entity.OrderItem;
import com.tcs.zipnest.exception.BusinessException;

class OrderItemBOTest {

    private OrderItemBO bo;

    @BeforeEach
    void setUp() {
        // fake DAO with no database: finds nothing, updates and deletes nothing
        OrderItemDao dao = (OrderItemDao) Proxy.newProxyInstance(OrderItemDao.class.getClassLoader(),
                new Class<?>[] { OrderItemDao.class }, (proxy, method, args) -> switch (method.getName()) {
                    case "findById" -> Optional.empty();
                    case "update", "deleteById" -> false;
                    default -> null;
                });
        bo = new OrderItemBO(dao);
    }

    private OrderItem valid() {
        OrderItem e = new OrderItem();
        e.setOrderId(1L);
        e.setProductId(1L);
        e.setBatchId(1L);
        e.setProductName("x");
        e.setQuantity(1);
        e.setMrpPaise(1L);
        e.setUnitPricePaise(1L);
        e.setLineTotalPaise(1L);
        return e;
    }

    @Test
    void addRejectsMissingOrderItem() {
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(null));
        assertEquals("OrderItem is missing", ex.getMessage());
    }

    @Test
    void addRejectsNullOrderId() {
        OrderItem e = new OrderItem();
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(e));
        assertEquals("order_id is required", ex.getMessage());
    }

    @Test
    void addRejectsNullProductId() {
        OrderItem e = new OrderItem();
        e.setOrderId(1L);
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(e));
        assertEquals("product_id is required", ex.getMessage());
    }

    @Test
    void addRejectsNullBatchId() {
        OrderItem e = new OrderItem();
        e.setOrderId(1L);
        e.setProductId(1L);
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(e));
        assertEquals("batch_id is required", ex.getMessage());
    }

    @Test
    void addRejectsBlankProductName() {
        OrderItem e = new OrderItem();
        e.setOrderId(1L);
        e.setProductId(1L);
        e.setBatchId(1L);
        e.setProductName(" ");
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(e));
        assertEquals("product_name is required", ex.getMessage());
    }

    @Test
    void addRejectsNullQuantity() {
        OrderItem e = new OrderItem();
        e.setOrderId(1L);
        e.setProductId(1L);
        e.setBatchId(1L);
        e.setProductName("x");
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(e));
        assertEquals("quantity is required", ex.getMessage());
    }

    @Test
    void addRejectsNullMrpPaise() {
        OrderItem e = new OrderItem();
        e.setOrderId(1L);
        e.setProductId(1L);
        e.setBatchId(1L);
        e.setProductName("x");
        e.setQuantity(1);
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(e));
        assertEquals("mrp_paise is required", ex.getMessage());
    }

    @Test
    void addRejectsNullUnitPricePaise() {
        OrderItem e = new OrderItem();
        e.setOrderId(1L);
        e.setProductId(1L);
        e.setBatchId(1L);
        e.setProductName("x");
        e.setQuantity(1);
        e.setMrpPaise(1L);
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(e));
        assertEquals("unit_price_paise is required", ex.getMessage());
    }

    @Test
    void addRejectsNullLineTotalPaise() {
        OrderItem e = new OrderItem();
        e.setOrderId(1L);
        e.setProductId(1L);
        e.setBatchId(1L);
        e.setProductName("x");
        e.setQuantity(1);
        e.setMrpPaise(1L);
        e.setUnitPricePaise(1L);
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(e));
        assertEquals("line_total_paise is required", ex.getMessage());
    }

    @Test
    void addAcceptsValidOrderItem() {
        OrderItem e = valid();
        assertDoesNotThrow(() -> bo.add(e));
    }

    @Test
    void getByIdRejectsUnknownId() {
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.getById(99L));
        assertEquals("OrderItem not found: 99", ex.getMessage());
    }

    @Test
    void modifyRejectsUnknownOrderItem() {
        OrderItem e = valid();
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.modify(e));
        assertEquals("OrderItem not found for update", ex.getMessage());
    }

    @Test
    void removeRejectsUnknownId() {
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.remove(99L));
        assertEquals("OrderItem not found: 99", ex.getMessage());
    }
}
