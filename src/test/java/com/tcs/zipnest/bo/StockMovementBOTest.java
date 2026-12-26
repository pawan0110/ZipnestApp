package com.tcs.zipnest.bo;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.lang.reflect.Proxy;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.tcs.zipnest.dao.StockMovementDao;
import com.tcs.zipnest.entity.StockMovement;
import com.tcs.zipnest.exception.BusinessException;

class StockMovementBOTest {

    private StockMovementBO bo;

    @BeforeEach
    void setUp() {
        // fake DAO with no database: finds nothing, updates and deletes nothing
        StockMovementDao dao = (StockMovementDao) Proxy.newProxyInstance(StockMovementDao.class.getClassLoader(),
                new Class<?>[] { StockMovementDao.class }, (proxy, method, args) -> switch (method.getName()) {
                    case "findById" -> Optional.empty();
                    case "update", "deleteById" -> false;
                    default -> null;
                });
        bo = new StockMovementBO(dao);
    }

    private StockMovement valid() {
        StockMovement e = new StockMovement();
        e.setBatchId(1L);
        e.setType(com.tcs.zipnest.enums.StockMovementType.values()[0]);
        e.setQuantity(1);
        return e;
    }

    @Test
    void addRejectsMissingStockMovement() {
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(null));
        assertEquals("StockMovement is missing", ex.getMessage());
    }

    @Test
    void addRejectsNullBatchId() {
        StockMovement e = new StockMovement();
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(e));
        assertEquals("batch_id is required", ex.getMessage());
    }

    @Test
    void addRejectsNullType() {
        StockMovement e = new StockMovement();
        e.setBatchId(1L);
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(e));
        assertEquals("type is required", ex.getMessage());
    }

    @Test
    void addRejectsNullQuantity() {
        StockMovement e = new StockMovement();
        e.setBatchId(1L);
        e.setType(com.tcs.zipnest.enums.StockMovementType.values()[0]);
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(e));
        assertEquals("quantity is required", ex.getMessage());
    }

    @Test
    void addAcceptsValidStockMovement() {
        StockMovement e = valid();
        assertDoesNotThrow(() -> bo.add(e));
    }

    @Test
    void getByIdRejectsUnknownId() {
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.getById(99L));
        assertEquals("StockMovement not found: 99", ex.getMessage());
    }

    @Test
    void modifyRejectsUnknownStockMovement() {
        StockMovement e = valid();
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.modify(e));
        assertEquals("StockMovement not found for update", ex.getMessage());
    }

    @Test
    void removeRejectsUnknownId() {
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.remove(99L));
        assertEquals("StockMovement not found: 99", ex.getMessage());
    }
}
