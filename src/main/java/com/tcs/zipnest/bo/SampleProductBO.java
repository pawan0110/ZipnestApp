package com.tcs.zipnest.bo;

import java.util.List;
import com.tcs.zipnest.dao.SampleProductDao;
import com.tcs.zipnest.entity.SampleProduct;
import com.tcs.zipnest.exception.BusinessException;

/** Business rules for "sample_product". Check the data here, then call the DAO. */
public class SampleProductBO {
    private final SampleProductDao dao;

    public SampleProductBO(SampleProductDao dao) {
        this.dao = dao;
    }

    public SampleProduct add(SampleProduct e) {
        validate(e);
        return dao.insert(e);
    }

    public SampleProduct getById(Long id) {
        return dao.findById(id)
                .orElseThrow(() -> new BusinessException("SampleProduct not found: " + id));
    }

    public List<SampleProduct> getAll() {
        return dao.findAll();
    }

    public void modify(SampleProduct e) {
        validate(e);
        if (!dao.update(e)) {
            throw new BusinessException("SampleProduct not found for update");
        }
    }

    public void remove(Long id) {
        if (!dao.deleteById(id)) {
            throw new BusinessException("SampleProduct not found: " + id);
        }
    }

    private void validate(SampleProduct e) {
        if (e == null) {
            throw new BusinessException("SampleProduct is missing");
        }
        if (e.getSku() == null || e.getSku().isBlank()) {
            throw new BusinessException("sku is required");
        }
        if (e.getName() == null || e.getName().isBlank()) {
            throw new BusinessException("name is required");
        }
        if (e.getCategoryId() == null) {
            throw new BusinessException("category_id is required");
        }
        if (e.getMrpPaise() == null) {
            throw new BusinessException("mrp_paise is required");
        }
        if (e.getCreatedBy() == null) {
            throw new BusinessException("created_by is required");
        }
    }
}
