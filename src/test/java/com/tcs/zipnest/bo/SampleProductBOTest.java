package com.tcs.zipnest.bo;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.lang.reflect.Proxy;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.tcs.zipnest.dao.SampleProductDao;
import com.tcs.zipnest.entity.SampleProduct;
import com.tcs.zipnest.exception.BusinessException;

class SampleProductBOTest {

    private SampleProductBO bo;

    @BeforeEach
    void setUp() {
        // fake DAO with no database: finds nothing, updates and deletes nothing
        SampleProductDao dao = (SampleProductDao) Proxy.newProxyInstance(SampleProductDao.class.getClassLoader(),
                new Class<?>[] { SampleProductDao.class }, (proxy, method, args) -> switch (method.getName()) {
                    case "findById" -> Optional.empty();
                    case "update", "deleteById" -> false;
                    default -> null;
                });
        bo = new SampleProductBO(dao);
    }

    private SampleProduct valid() {
        SampleProduct e = new SampleProduct();
        e.setSku("x");
        e.setName("x");
        e.setCategoryId(1L);
        e.setMrpPaise(1L);
        e.setCreatedBy(1L);
        return e;
    }

    @Test
    void addRejectsMissingSampleProduct() {
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(null));
        assertEquals("SampleProduct is missing", ex.getMessage());
    }

    @Test
    void addRejectsBlankSku() {
        SampleProduct e = new SampleProduct();
        e.setSku(" ");
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(e));
        assertEquals("sku is required", ex.getMessage());
    }

    @Test
    void addRejectsBlankName() {
        SampleProduct e = new SampleProduct();
        e.setSku("x");
        e.setName(" ");
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(e));
        assertEquals("name is required", ex.getMessage());
    }

    @Test
    void addRejectsNullCategoryId() {
        SampleProduct e = new SampleProduct();
        e.setSku("x");
        e.setName("x");
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(e));
        assertEquals("category_id is required", ex.getMessage());
    }

    @Test
    void addRejectsNullMrpPaise() {
        SampleProduct e = new SampleProduct();
        e.setSku("x");
        e.setName("x");
        e.setCategoryId(1L);
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(e));
        assertEquals("mrp_paise is required", ex.getMessage());
    }

    @Test
    void addRejectsNullCreatedBy() {
        SampleProduct e = new SampleProduct();
        e.setSku("x");
        e.setName("x");
        e.setCategoryId(1L);
        e.setMrpPaise(1L);
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(e));
        assertEquals("created_by is required", ex.getMessage());
    }

    @Test
    void addAcceptsValidSampleProduct() {
        SampleProduct e = valid();
        assertDoesNotThrow(() -> bo.add(e));
    }

    @Test
    void getByIdRejectsUnknownId() {
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.getById(99L));
        assertEquals("SampleProduct not found: 99", ex.getMessage());
    }

    @Test
    void modifyRejectsUnknownSampleProduct() {
        SampleProduct e = valid();
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.modify(e));
        assertEquals("SampleProduct not found for update", ex.getMessage());
    }

    @Test
    void removeRejectsUnknownId() {
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.remove(99L));
        assertEquals("SampleProduct not found: 99", ex.getMessage());
    }
}
