package com.tcs.zipnest.bo;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.lang.reflect.Proxy;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.tcs.zipnest.dao.OfferDao;
import com.tcs.zipnest.entity.Offer;
import com.tcs.zipnest.exception.BusinessException;

class OfferBOTest {

    private OfferBO bo;

    @BeforeEach
    void setUp() {
        // fake DAO with no database: finds nothing, updates and deletes nothing
        OfferDao dao = (OfferDao) Proxy.newProxyInstance(OfferDao.class.getClassLoader(),
                new Class<?>[] { OfferDao.class }, (proxy, method, args) -> switch (method.getName()) {
                    case "findById" -> Optional.empty();
                    case "update", "deleteById" -> false;
                    default -> null;
                });
        bo = new OfferBO(dao);
    }

    private Offer valid() {
        Offer e = new Offer();
        e.setBatchId(1L);
        e.setStageCode(com.tcs.zipnest.enums.ExpiryStageCode.values()[0]);
        e.setDiscountPct(1);
        e.setRequestedBy(1L);
        return e;
    }

    @Test
    void addRejectsMissingOffer() {
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(null));
        assertEquals("Offer is missing", ex.getMessage());
    }

    @Test
    void addRejectsNullBatchId() {
        Offer e = new Offer();
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(e));
        assertEquals("batch_id is required", ex.getMessage());
    }

    @Test
    void addRejectsNullStageCode() {
        Offer e = new Offer();
        e.setBatchId(1L);
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(e));
        assertEquals("stage_code is required", ex.getMessage());
    }

    @Test
    void addRejectsNullDiscountPct() {
        Offer e = new Offer();
        e.setBatchId(1L);
        e.setStageCode(com.tcs.zipnest.enums.ExpiryStageCode.values()[0]);
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(e));
        assertEquals("discount_pct is required", ex.getMessage());
    }

    @Test
    void addRejectsNullRequestedBy() {
        Offer e = new Offer();
        e.setBatchId(1L);
        e.setStageCode(com.tcs.zipnest.enums.ExpiryStageCode.values()[0]);
        e.setDiscountPct(1);
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(e));
        assertEquals("requested_by is required", ex.getMessage());
    }

    @Test
    void addAcceptsValidOffer() {
        Offer e = valid();
        assertDoesNotThrow(() -> bo.add(e));
    }

    @Test
    void getByIdRejectsUnknownId() {
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.getById(99L));
        assertEquals("Offer not found: 99", ex.getMessage());
    }

    @Test
    void modifyRejectsUnknownOffer() {
        Offer e = valid();
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.modify(e));
        assertEquals("Offer not found for update", ex.getMessage());
    }

    @Test
    void removeRejectsUnknownId() {
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.remove(99L));
        assertEquals("Offer not found: 99", ex.getMessage());
    }
}
