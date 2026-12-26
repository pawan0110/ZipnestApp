package com.tcs.zipnest.bo;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.lang.reflect.Proxy;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.tcs.zipnest.dao.OrderDao;
import com.tcs.zipnest.entity.Order;
import com.tcs.zipnest.exception.BusinessException;

class OrderBOTest {

    private OrderBO bo;

    @BeforeEach
    void setUp() {
        // fake DAO with no database: finds nothing, updates and deletes nothing
        OrderDao dao = (OrderDao) Proxy.newProxyInstance(OrderDao.class.getClassLoader(),
                new Class<?>[] { OrderDao.class }, (proxy, method, args) -> switch (method.getName()) {
                    case "findById" -> Optional.empty();
                    case "update", "deleteById" -> false;
                    default -> null;
                });
        bo = new OrderBO(dao);
    }

    private Order valid() {
        Order e = new Order();
        e.setOrderNo("x");
        e.setIdempotencyKey("x");
        e.setCustomerId(1L);
        e.setDarkStoreId(1L);
        e.setAddressId(1L);
        e.setDeliveryAddress("x");
        e.setDistanceKm(java.math.BigDecimal.ONE);
        e.setEtaMinutes((short) 1);
        e.setMrpTotalPaise(1L);
        e.setPayablePaise(1L);
        return e;
    }

    @Test
    void addRejectsMissingOrder() {
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(null));
        assertEquals("Order is missing", ex.getMessage());
    }

    @Test
    void addRejectsBlankOrderNo() {
        Order e = new Order();
        e.setOrderNo(" ");
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(e));
        assertEquals("order_no is required", ex.getMessage());
    }

    @Test
    void addRejectsBlankIdempotencyKey() {
        Order e = new Order();
        e.setOrderNo("x");
        e.setIdempotencyKey(" ");
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(e));
        assertEquals("idempotency_key is required", ex.getMessage());
    }

    @Test
    void addRejectsNullCustomerId() {
        Order e = new Order();
        e.setOrderNo("x");
        e.setIdempotencyKey("x");
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(e));
        assertEquals("customer_id is required", ex.getMessage());
    }

    @Test
    void addRejectsNullDarkStoreId() {
        Order e = new Order();
        e.setOrderNo("x");
        e.setIdempotencyKey("x");
        e.setCustomerId(1L);
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(e));
        assertEquals("dark_store_id is required", ex.getMessage());
    }

    @Test
    void addRejectsNullAddressId() {
        Order e = new Order();
        e.setOrderNo("x");
        e.setIdempotencyKey("x");
        e.setCustomerId(1L);
        e.setDarkStoreId(1L);
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(e));
        assertEquals("address_id is required", ex.getMessage());
    }

    @Test
    void addRejectsBlankDeliveryAddress() {
        Order e = new Order();
        e.setOrderNo("x");
        e.setIdempotencyKey("x");
        e.setCustomerId(1L);
        e.setDarkStoreId(1L);
        e.setAddressId(1L);
        e.setDeliveryAddress(" ");
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(e));
        assertEquals("delivery_address is required", ex.getMessage());
    }

    @Test
    void addRejectsNullDistanceKm() {
        Order e = new Order();
        e.setOrderNo("x");
        e.setIdempotencyKey("x");
        e.setCustomerId(1L);
        e.setDarkStoreId(1L);
        e.setAddressId(1L);
        e.setDeliveryAddress("x");
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(e));
        assertEquals("distance_km is required", ex.getMessage());
    }

    @Test
    void addRejectsNullEtaMinutes() {
        Order e = new Order();
        e.setOrderNo("x");
        e.setIdempotencyKey("x");
        e.setCustomerId(1L);
        e.setDarkStoreId(1L);
        e.setAddressId(1L);
        e.setDeliveryAddress("x");
        e.setDistanceKm(java.math.BigDecimal.ONE);
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(e));
        assertEquals("eta_minutes is required", ex.getMessage());
    }

    @Test
    void addRejectsNullMrpTotalPaise() {
        Order e = new Order();
        e.setOrderNo("x");
        e.setIdempotencyKey("x");
        e.setCustomerId(1L);
        e.setDarkStoreId(1L);
        e.setAddressId(1L);
        e.setDeliveryAddress("x");
        e.setDistanceKm(java.math.BigDecimal.ONE);
        e.setEtaMinutes((short) 1);
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(e));
        assertEquals("mrp_total_paise is required", ex.getMessage());
    }

    @Test
    void addRejectsNullPayablePaise() {
        Order e = new Order();
        e.setOrderNo("x");
        e.setIdempotencyKey("x");
        e.setCustomerId(1L);
        e.setDarkStoreId(1L);
        e.setAddressId(1L);
        e.setDeliveryAddress("x");
        e.setDistanceKm(java.math.BigDecimal.ONE);
        e.setEtaMinutes((short) 1);
        e.setMrpTotalPaise(1L);
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(e));
        assertEquals("payable_paise is required", ex.getMessage());
    }

    @Test
    void addAcceptsValidOrder() {
        Order e = valid();
        assertDoesNotThrow(() -> bo.add(e));
    }

    @Test
    void getByIdRejectsUnknownId() {
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.getById(99L));
        assertEquals("Order not found: 99", ex.getMessage());
    }

    @Test
    void modifyRejectsUnknownOrder() {
        Order e = valid();
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.modify(e));
        assertEquals("Order not found for update", ex.getMessage());
    }

    @Test
    void removeRejectsUnknownId() {
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.remove(99L));
        assertEquals("Order not found: 99", ex.getMessage());
    }
}
