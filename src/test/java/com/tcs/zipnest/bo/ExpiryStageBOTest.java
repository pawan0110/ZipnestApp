package com.tcs.zipnest.bo;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.lang.reflect.Proxy;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.tcs.zipnest.dao.ExpiryStageDao;
import com.tcs.zipnest.entity.ExpiryStage;
import com.tcs.zipnest.exception.BusinessException;

class ExpiryStageBOTest {

    private ExpiryStageBO bo;

    @BeforeEach
    void setUp() {
        // fake DAO with no database: finds nothing, updates and deletes nothing
        ExpiryStageDao dao = (ExpiryStageDao) Proxy.newProxyInstance(ExpiryStageDao.class.getClassLoader(),
                new Class<?>[] { ExpiryStageDao.class }, (proxy, method, args) -> switch (method.getName()) {
                    case "findById" -> Optional.empty();
                    case "update", "deleteById" -> false;
                    default -> null;
                });
        bo = new ExpiryStageBO(dao);
    }

    private ExpiryStage valid() {
        ExpiryStage e = new ExpiryStage();
        e.setCode(com.tcs.zipnest.enums.ExpiryStageCode.values()[0]);
        e.setMinUsedPct(java.math.BigDecimal.ONE);
        e.setDiscountPct(1);
        e.setSortOrder((short) 1);
        return e;
    }

    @Test
    void addRejectsMissingExpiryStage() {
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(null));
        assertEquals("ExpiryStage is missing", ex.getMessage());
    }

    @Test
    void addRejectsNullCode() {
        ExpiryStage e = new ExpiryStage();
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(e));
        assertEquals("code is required", ex.getMessage());
    }

    @Test
    void addRejectsNullMinUsedPct() {
        ExpiryStage e = new ExpiryStage();
        e.setCode(com.tcs.zipnest.enums.ExpiryStageCode.values()[0]);
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(e));
        assertEquals("min_used_pct is required", ex.getMessage());
    }

    @Test
    void addRejectsNullDiscountPct() {
        ExpiryStage e = new ExpiryStage();
        e.setCode(com.tcs.zipnest.enums.ExpiryStageCode.values()[0]);
        e.setMinUsedPct(java.math.BigDecimal.ONE);
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(e));
        assertEquals("discount_pct is required", ex.getMessage());
    }

    @Test
    void addRejectsNullSortOrder() {
        ExpiryStage e = new ExpiryStage();
        e.setCode(com.tcs.zipnest.enums.ExpiryStageCode.values()[0]);
        e.setMinUsedPct(java.math.BigDecimal.ONE);
        e.setDiscountPct(1);
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(e));
        assertEquals("sort_order is required", ex.getMessage());
    }

    @Test
    void addAcceptsValidExpiryStage() {
        ExpiryStage e = valid();
        assertDoesNotThrow(() -> bo.add(e));
    }

    @Test
    void getByIdRejectsUnknownId() {
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.getById(com.tcs.zipnest.enums.ExpiryStageCode.values()[0]));
        assertEquals("ExpiryStage not found: FRESH", ex.getMessage());
    }

    @Test
    void modifyRejectsUnknownExpiryStage() {
        ExpiryStage e = valid();
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.modify(e));
        assertEquals("ExpiryStage not found for update", ex.getMessage());
    }

    @Test
    void removeRejectsUnknownId() {
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.remove(com.tcs.zipnest.enums.ExpiryStageCode.values()[0]));
        assertEquals("ExpiryStage not found: FRESH", ex.getMessage());
    }
}
