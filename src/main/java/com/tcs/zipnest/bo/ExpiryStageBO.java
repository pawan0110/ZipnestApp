package com.tcs.zipnest.bo;

import java.util.List;
import com.tcs.zipnest.dao.ExpiryStageDao;
import com.tcs.zipnest.entity.ExpiryStage;
import com.tcs.zipnest.enums.ExpiryStageCode;
import com.tcs.zipnest.exception.BusinessException;

/** Business rules for "expiry_stage". Check the data here, then call the DAO. */
public class ExpiryStageBO {
    private final ExpiryStageDao dao;

    public ExpiryStageBO(ExpiryStageDao dao) {
        this.dao = dao;
    }

    public ExpiryStage add(ExpiryStage e) {
        validate(e);
        return dao.insert(e);
    }

    public ExpiryStage getById(ExpiryStageCode id) {
        return dao.findById(id)
                .orElseThrow(() -> new BusinessException("ExpiryStage not found: " + id));
    }

    public List<ExpiryStage> getAll() {
        return dao.findAll();
    }

    public void modify(ExpiryStage e) {
        validate(e);
        if (!dao.update(e)) {
            throw new BusinessException("ExpiryStage not found for update");
        }
    }

    public void remove(ExpiryStageCode id) {
        if (!dao.deleteById(id)) {
            throw new BusinessException("ExpiryStage not found: " + id);
        }
    }

    private void validate(ExpiryStage e) {
        if (e == null) {
            throw new BusinessException("ExpiryStage is missing");
        }
        if (e.getCode() == null) {
            throw new BusinessException("code is required");
        }
        if (e.getMinUsedPct() == null) {
            throw new BusinessException("min_used_pct is required");
        }
        if (e.getDiscountPct() == null) {
            throw new BusinessException("discount_pct is required");
        }
        if (e.getSortOrder() == null) {
            throw new BusinessException("sort_order is required");
        }
    }
}
