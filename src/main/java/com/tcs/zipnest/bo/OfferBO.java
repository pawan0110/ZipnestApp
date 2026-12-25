package com.tcs.zipnest.bo;

import java.util.List;
import com.tcs.zipnest.dao.OfferDao;
import com.tcs.zipnest.entity.Offer;
import com.tcs.zipnest.exception.BusinessException;

/** Business rules for "offer". Check the data here, then call the DAO. */
public class OfferBO {
    private final OfferDao dao;

    public OfferBO(OfferDao dao) {
        this.dao = dao;
    }

    public Offer add(Offer e) {
        validate(e);
        return dao.insert(e);
    }

    public Offer getById(Long id) {
        return dao.findById(id)
                .orElseThrow(() -> new BusinessException("Offer not found: " + id));
    }

    public List<Offer> getAll() {
        return dao.findAll();
    }

    public void modify(Offer e) {
        validate(e);
        if (!dao.update(e)) {
            throw new BusinessException("Offer not found for update");
        }
    }

    public void remove(Long id) {
        if (!dao.deleteById(id)) {
            throw new BusinessException("Offer not found: " + id);
        }
    }

    private void validate(Offer e) {
        if (e == null) {
            throw new BusinessException("Offer is missing");
        }
        if (e.getBatchId() == null) {
            throw new BusinessException("batch_id is required");
        }
        if (e.getStageCode() == null) {
            throw new BusinessException("stage_code is required");
        }
        if (e.getDiscountPct() == null) {
            throw new BusinessException("discount_pct is required");
        }
        if (e.getRequestedBy() == null) {
            throw new BusinessException("requested_by is required");
        }
    }
}
