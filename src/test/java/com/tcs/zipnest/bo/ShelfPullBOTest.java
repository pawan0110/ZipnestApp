package com.tcs.zipnest.bo;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.lang.reflect.Proxy;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.tcs.zipnest.dao.ShelfPullDao;
import com.tcs.zipnest.entity.ShelfPull;
import com.tcs.zipnest.exception.BusinessException;

class ShelfPullBOTest {

    private ShelfPullBO bo;

    @BeforeEach
    void setUp() {
        // fake DAO with no database: finds nothing, updates and deletes nothing
        ShelfPullDao dao = (ShelfPullDao) Proxy.newProxyInstance(ShelfPullDao.class.getClassLoader(),
                new Class<?>[] { ShelfPullDao.class }, (proxy, method, args) -> switch (method.getName()) {
                    case "findById" -> Optional.empty();
                    case "update", "deleteById" -> false;
                    default -> null;
                });
        bo = new ShelfPullBO(dao);
    }

    private ShelfPull valid() {
        ShelfPull e = new ShelfPull();
        e.setBatchId(1L);
        e.setQuantity(1);
        e.setReason(com.tcs.zipnest.enums.ShelfPullReason.values()[0]);
        e.setAction(com.tcs.zipnest.enums.ShelfPullAction.values()[0]);
        e.setRequestedBy(1L);
        return e;
    }

    @Test
    void addRejectsMissingShelfPull() {
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(null));
        assertEquals("ShelfPull is missing", ex.getMessage());
    }

    @Test
    void addRejectsNullBatchId() {
        ShelfPull e = new ShelfPull();
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(e));
        assertEquals("batch_id is required", ex.getMessage());
    }

    @Test
    void addRejectsNullQuantity() {
        ShelfPull e = new ShelfPull();
        e.setBatchId(1L);
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(e));
        assertEquals("quantity is required", ex.getMessage());
    }

    @Test
    void addRejectsNullReason() {
        ShelfPull e = new ShelfPull();
        e.setBatchId(1L);
        e.setQuantity(1);
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(e));
        assertEquals("reason is required", ex.getMessage());
    }

    @Test
    void addRejectsNullAction() {
        ShelfPull e = new ShelfPull();
        e.setBatchId(1L);
        e.setQuantity(1);
        e.setReason(com.tcs.zipnest.enums.ShelfPullReason.values()[0]);
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(e));
        assertEquals("action is required", ex.getMessage());
    }

    @Test
    void addRejectsNullRequestedBy() {
        ShelfPull e = new ShelfPull();
        e.setBatchId(1L);
        e.setQuantity(1);
        e.setReason(com.tcs.zipnest.enums.ShelfPullReason.values()[0]);
        e.setAction(com.tcs.zipnest.enums.ShelfPullAction.values()[0]);
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(e));
        assertEquals("requested_by is required", ex.getMessage());
    }

    @Test
    void addAcceptsValidShelfPull() {
        ShelfPull e = valid();
        assertDoesNotThrow(() -> bo.add(e));
    }

    @Test
    void getByIdRejectsUnknownId() {
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.getById(99L));
        assertEquals("ShelfPull not found: 99", ex.getMessage());
    }

    @Test
    void modifyRejectsUnknownShelfPull() {
        ShelfPull e = valid();
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.modify(e));
        assertEquals("ShelfPull not found for update", ex.getMessage());
    }

    @Test
    void removeRejectsUnknownId() {
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.remove(99L));
        assertEquals("ShelfPull not found: 99", ex.getMessage());
    }
}
