package com.tcs.zipnest.bo;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.lang.reflect.Proxy;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.tcs.zipnest.dao.ProductDao;
import com.tcs.zipnest.entity.Product;
import com.tcs.zipnest.exception.BusinessException;

class ProductBOTest {

    private ProductBO bo;

    @BeforeEach
    void setUp() {
        // fake DAO with no database: finds nothing, updates and deletes nothing
        ProductDao dao = (ProductDao) Proxy.newProxyInstance(ProductDao.class.getClassLoader(),
                new Class<?>[] { ProductDao.class }, (proxy, method, args) -> switch (method.getName()) {
                    case "findById" -> Optional.empty();
                    case "update", "deleteById" -> false;
                    default -> null;
                });
        bo = new ProductBO(dao);
    }

    private Product valid() {
        Product e = new Product();
        e.setDarkStoreId(1L);
        e.setSampleProductId(1L);
        e.setMrpPaise(1L);
        e.setListedBy(1L);
        return e;
    }

    @Test
    void addRejectsMissingProduct() {
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(null));
        assertEquals("Product is missing", ex.getMessage());
    }

    @Test
    void addRejectsNullDarkStoreId() {
        Product e = new Product();
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(e));
        assertEquals("dark_store_id is required", ex.getMessage());
    }

    @Test
    void addRejectsNullSampleProductId() {
        Product e = new Product();
        e.setDarkStoreId(1L);
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(e));
        assertEquals("sample_product_id is required", ex.getMessage());
    }

    @Test
    void addRejectsNullMrpPaise() {
        Product e = new Product();
        e.setDarkStoreId(1L);
        e.setSampleProductId(1L);
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(e));
        assertEquals("mrp_paise is required", ex.getMessage());
    }

    @Test
    void addRejectsNullListedBy() {
        Product e = new Product();
        e.setDarkStoreId(1L);
        e.setSampleProductId(1L);
        e.setMrpPaise(1L);
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(e));
        assertEquals("listed_by is required", ex.getMessage());
    }

    @Test
    void addAcceptsValidProduct() {
        Product e = valid();
        assertDoesNotThrow(() -> bo.add(e));
    }

    @Test
    void getByIdRejectsUnknownId() {
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.getById(99L));
        assertEquals("Product not found: 99", ex.getMessage());
    }

    @Test
    void modifyRejectsUnknownProduct() {
        Product e = valid();
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.modify(e));
        assertEquals("Product not found for update", ex.getMessage());
    }

    @Test
    void removeRejectsUnknownId() {
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.remove(99L));
        assertEquals("Product not found: 99", ex.getMessage());
    }
}
