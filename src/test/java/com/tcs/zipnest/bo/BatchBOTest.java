package com.tcs.zipnest.bo;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.lang.reflect.Proxy;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.tcs.zipnest.dao.BatchDao;
import com.tcs.zipnest.entity.Batch;
import com.tcs.zipnest.exception.BusinessException;

class BatchBOTest {

    private BatchBO bo;

    @BeforeEach
    void setUp() {
        // fake DAO with no database: finds nothing, updates and deletes nothing
        BatchDao dao = (BatchDao) Proxy.newProxyInstance(BatchDao.class.getClassLoader(),
                new Class<?>[] { BatchDao.class }, (proxy, method, args) -> switch (method.getName()) {
                    case "findById" -> Optional.empty();
                    case "update", "deleteById" -> false;
                    default -> null;
                });
        bo = new BatchBO(dao);
    }

    private Batch valid() {
        Batch e = new Batch();
        e.setProductId(1L);
        e.setBatchNo("x");
        e.setReceivedQty(1);
        e.setAvailableQty(1);
        e.setReceivedBy(1L);
        return e;
    }

    @Test
    void addRejectsMissingBatch() {
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(null));
        assertEquals("Batch is missing", ex.getMessage());
    }

    @Test
    void addRejectsNullProductId() {
        Batch e = new Batch();
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(e));
        assertEquals("product_id is required", ex.getMessage());
    }

    @Test
    void addRejectsBlankBatchNo() {
        Batch e = new Batch();
        e.setProductId(1L);
        e.setBatchNo(" ");
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(e));
        assertEquals("batch_no is required", ex.getMessage());
    }

    @Test
    void addRejectsNullReceivedQty() {
        Batch e = new Batch();
        e.setProductId(1L);
        e.setBatchNo("x");
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(e));
        assertEquals("received_qty is required", ex.getMessage());
    }

    @Test
    void addRejectsNullAvailableQty() {
        Batch e = new Batch();
        e.setProductId(1L);
        e.setBatchNo("x");
        e.setReceivedQty(1);
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(e));
        assertEquals("available_qty is required", ex.getMessage());
    }

    @Test
    void addRejectsNullReceivedBy() {
        Batch e = new Batch();
        e.setProductId(1L);
        e.setBatchNo("x");
        e.setReceivedQty(1);
        e.setAvailableQty(1);
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(e));
        assertEquals("received_by is required", ex.getMessage());
    }

    @Test
    void addAcceptsValidBatch() {
        Batch e = valid();
        assertDoesNotThrow(() -> bo.add(e));
    }

    @Test
    void getByIdRejectsUnknownId() {
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.getById(99L));
        assertEquals("Batch not found: 99", ex.getMessage());
    }

    @Test
    void modifyRejectsUnknownBatch() {
        Batch e = valid();
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.modify(e));
        assertEquals("Batch not found for update", ex.getMessage());
    }

    @Test
    void removeRejectsUnknownId() {
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.remove(99L));
        assertEquals("Batch not found: 99", ex.getMessage());
    }
}
