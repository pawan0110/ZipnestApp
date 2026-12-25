package com.tcs.zipnest.bo;

import java.util.List;
import com.tcs.zipnest.dao.BatchDao;
import com.tcs.zipnest.entity.Batch;
import com.tcs.zipnest.exception.BusinessException;

/** Business rules for "batch". Check the data here, then call the DAO. */
public class BatchBO {
    private final BatchDao dao;

    public BatchBO(BatchDao dao) {
        this.dao = dao;
    }

    public Batch add(Batch e) {
        validate(e);
        return dao.insert(e);
    }

    public Batch getById(Long id) {
        return dao.findById(id)
                .orElseThrow(() -> new BusinessException("Batch not found: " + id));
    }

    public List<Batch> getAll() {
        return dao.findAll();
    }

    public void modify(Batch e) {
        validate(e);
        if (!dao.update(e)) {
            throw new BusinessException("Batch not found for update");
        }
    }

    public void remove(Long id) {
        if (!dao.deleteById(id)) {
            throw new BusinessException("Batch not found: " + id);
        }
    }

    private void validate(Batch e) {
        if (e == null) {
            throw new BusinessException("Batch is missing");
        }
        if (e.getProductId() == null) {
            throw new BusinessException("product_id is required");
        }
        if (e.getBatchNo() == null || e.getBatchNo().isBlank()) {
            throw new BusinessException("batch_no is required");
        }
        if (e.getReceivedQty() == null) {
            throw new BusinessException("received_qty is required");
        }
        if (e.getAvailableQty() == null) {
            throw new BusinessException("available_qty is required");
        }
        if (e.getReceivedBy() == null) {
            throw new BusinessException("received_by is required");
        }
    }
}
