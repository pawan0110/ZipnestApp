package com.tcs.zipnest.bo;

import java.util.List;
import com.tcs.zipnest.dao.StockMovementDao;
import com.tcs.zipnest.entity.StockMovement;
import com.tcs.zipnest.exception.BusinessException;

/** Business rules for "stock_movement". Check the data here, then call the DAO. */
public class StockMovementBO {
    private final StockMovementDao dao;

    public StockMovementBO(StockMovementDao dao) {
        this.dao = dao;
    }

    public StockMovement add(StockMovement e) {
        validate(e);
        return dao.insert(e);
    }

    public StockMovement getById(Long id) {
        return dao.findById(id)
                .orElseThrow(() -> new BusinessException("StockMovement not found: " + id));
    }

    public List<StockMovement> getAll() {
        return dao.findAll();
    }

    public void modify(StockMovement e) {
        validate(e);
        if (!dao.update(e)) {
            throw new BusinessException("StockMovement not found for update");
        }
    }

    public void remove(Long id) {
        if (!dao.deleteById(id)) {
            throw new BusinessException("StockMovement not found: " + id);
        }
    }

    private void validate(StockMovement e) {
        if (e == null) {
            throw new BusinessException("StockMovement is missing");
        }
        if (e.getBatchId() == null) {
            throw new BusinessException("batch_id is required");
        }
        if (e.getType() == null) {
            throw new BusinessException("type is required");
        }
        if (e.getQuantity() == null) {
            throw new BusinessException("quantity is required");
        }
    }
}
