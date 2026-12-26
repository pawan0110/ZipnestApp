package com.tcs.zipnest.bo;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.lang.reflect.Proxy;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.tcs.zipnest.dao.CartDao;
import com.tcs.zipnest.entity.Cart;
import com.tcs.zipnest.exception.BusinessException;

class CartBOTest {

    private CartBO bo;

    @BeforeEach
    void setUp() {
        // fake DAO with no database: finds nothing, updates and deletes nothing
        CartDao dao = (CartDao) Proxy.newProxyInstance(CartDao.class.getClassLoader(),
                new Class<?>[] { CartDao.class }, (proxy, method, args) -> switch (method.getName()) {
                    case "findById" -> Optional.empty();
                    case "update", "deleteById" -> false;
                    default -> null;
                });
        bo = new CartBO(dao);
    }

    private Cart valid() {
        Cart e = new Cart();
        e.setCustomerId(1L);
        e.setDarkStoreId(1L);
        return e;
    }

    @Test
    void addRejectsMissingCart() {
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(null));
        assertEquals("Cart is missing", ex.getMessage());
    }

    @Test
    void addRejectsNullCustomerId() {
        Cart e = new Cart();
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(e));
        assertEquals("customer_id is required", ex.getMessage());
    }

    @Test
    void addRejectsNullDarkStoreId() {
        Cart e = new Cart();
        e.setCustomerId(1L);
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(e));
        assertEquals("dark_store_id is required", ex.getMessage());
    }

    @Test
    void addAcceptsValidCart() {
        Cart e = valid();
        assertDoesNotThrow(() -> bo.add(e));
    }

    @Test
    void getByIdRejectsUnknownId() {
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.getById(99L));
        assertEquals("Cart not found: 99", ex.getMessage());
    }

    @Test
    void modifyRejectsUnknownCart() {
        Cart e = valid();
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.modify(e));
        assertEquals("Cart not found for update", ex.getMessage());
    }

    @Test
    void removeRejectsUnknownId() {
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.remove(99L));
        assertEquals("Cart not found: 99", ex.getMessage());
    }
}
