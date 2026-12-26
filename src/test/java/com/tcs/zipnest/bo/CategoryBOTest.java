package com.tcs.zipnest.bo;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.lang.reflect.Proxy;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.tcs.zipnest.dao.CategoryDao;
import com.tcs.zipnest.entity.Category;
import com.tcs.zipnest.exception.BusinessException;

class CategoryBOTest {

    private CategoryBO bo;

    @BeforeEach
    void setUp() {
        // fake DAO with no database: finds nothing, updates and deletes nothing
        CategoryDao dao = (CategoryDao) Proxy.newProxyInstance(CategoryDao.class.getClassLoader(),
                new Class<?>[] { CategoryDao.class }, (proxy, method, args) -> switch (method.getName()) {
                    case "findById" -> Optional.empty();
                    case "update", "deleteById" -> false;
                    default -> null;
                });
        bo = new CategoryBO(dao);
    }

    private Category valid() {
        Category e = new Category();
        e.setName("x");
        return e;
    }

    @Test
    void addRejectsMissingCategory() {
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(null));
        assertEquals("Category is missing", ex.getMessage());
    }

    @Test
    void addRejectsBlankName() {
        Category e = new Category();
        e.setName(" ");
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(e));
        assertEquals("name is required", ex.getMessage());
    }

    @Test
    void addAcceptsValidCategory() {
        Category e = valid();
        assertDoesNotThrow(() -> bo.add(e));
    }

    @Test
    void getByIdRejectsUnknownId() {
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.getById(99L));
        assertEquals("Category not found: 99", ex.getMessage());
    }

    @Test
    void modifyRejectsUnknownCategory() {
        Category e = valid();
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.modify(e));
        assertEquals("Category not found for update", ex.getMessage());
    }

    @Test
    void removeRejectsUnknownId() {
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.remove(99L));
        assertEquals("Category not found: 99", ex.getMessage());
    }
}
