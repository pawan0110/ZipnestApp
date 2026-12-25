package com.tcs.zipnest.bo;

import java.util.List;
import com.tcs.zipnest.dao.ShelfPullDao;
import com.tcs.zipnest.entity.ShelfPull;
import com.tcs.zipnest.exception.BusinessException;

/** Business rules for "shelf_pull". Check the data here, then call the DAO. */
public class ShelfPullBO {
    private final ShelfPullDao dao;

    public ShelfPullBO(ShelfPullDao dao) {
        this.dao = dao;
    }

    public ShelfPull add(ShelfPull e) {
        validate(e);
        return dao.insert(e);
    }

    public ShelfPull getById(Long id) {
        return dao.findById(id)
                .orElseThrow(() -> new BusinessException("ShelfPull not found: " + id));
    }

    public List<ShelfPull> getAll() {
        return dao.findAll();
    }

    public void modify(ShelfPull e) {
        validate(e);
        if (!dao.update(e)) {
            throw new BusinessException("ShelfPull not found for update");
        }
    }

    public void remove(Long id) {
        if (!dao.deleteById(id)) {
            throw new BusinessException("ShelfPull not found: " + id);
        }
    }

    private void validate(ShelfPull e) {
        if (e == null) {
            throw new BusinessException("ShelfPull is missing");
        }
        if (e.getBatchId() == null) {
            throw new BusinessException("batch_id is required");
        }
        if (e.getQuantity() == null) {
            throw new BusinessException("quantity is required");
        }
        if (e.getReason() == null) {
            throw new BusinessException("reason is required");
        }
        if (e.getAction() == null) {
            throw new BusinessException("action is required");
        }
        if (e.getRequestedBy() == null) {
            throw new BusinessException("requested_by is required");
        }
    }
}
