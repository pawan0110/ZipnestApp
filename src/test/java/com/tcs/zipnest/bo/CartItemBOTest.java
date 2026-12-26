package com.tcs.zipnest.bo;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.lang.reflect.Proxy;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.tcs.zipnest.dao.CartItemDao;
import com.tcs.zipnest.entity.CartItem;
import com.tcs.zipnest.exception.BusinessException;

class CartItemBOTest {

    private CartItemBO bo;

    @BeforeEach
    void setUp() {
        // fake DAO with no database: finds nothing, updates and deletes nothing
        CartItemDao dao = (CartItemDao) Proxy.newProxyInstance(CartItemDao.class.getClassLoader(),
                new Class<?>[] { CartItemDao.class }, (proxy, method, args) -> switch (method.getName()) {
                    case "findById" -> Optional.empty();
                    case "update", "deleteById" -> false;
                    default -> null;
                });
        bo = new CartItemBO(dao);
    }

    private CartItem valid() {
        CartItem e = new CartItem();
        e.setCartId(1L);
        e.setProductId(1L);
        e.setQuantity(1);
        return e;
    }

    @Test
    void addRejectsMissingCartItem() {
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(null));
        assertEquals("CartItem is missing", ex.getMessage());
    }

    @Test
    void addRejectsNullCartId() {
        CartItem e = new CartItem();
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(e));
        assertEquals("cart_id is required", ex.getMessage());
    }

    @Test
    void addRejectsNullProductId() {
        CartItem e = new CartItem();
        e.setCartId(1L);
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(e));
        assertEquals("product_id is required", ex.getMessage());
    }

    @Test
    void addRejectsNullQuantity() {
        CartItem e = new CartItem();
        e.setCartId(1L);
        e.setProductId(1L);
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(e));
        assertEquals("quantity is required", ex.getMessage());
    }

    @Test
    void addAcceptsValidCartItem() {
        CartItem e = valid();
        assertDoesNotThrow(() -> bo.add(e));
    }

    @Test
    void getByIdRejectsUnknownId() {
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.getById(99L));
        assertEquals("CartItem not found: 99", ex.getMessage());
    }

    @Test
    void modifyRejectsUnknownCartItem() {
        CartItem e = valid();
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.modify(e));
        assertEquals("CartItem not found for update", ex.getMessage());
    }

    @Test
    void removeRejectsUnknownId() {
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.remove(99L));
        assertEquals("CartItem not found: 99", ex.getMessage());
    }
}
