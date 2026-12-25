package com.tcs.zipnest.bo;

import java.util.List;
import com.tcs.zipnest.dao.RefundDao;
import com.tcs.zipnest.entity.Refund;
import com.tcs.zipnest.exception.BusinessException;

/** Business rules for "refund". Check the data here, then call the DAO. */
public class RefundBO {
    private final RefundDao dao;

    public RefundBO(RefundDao dao) {
        this.dao = dao;
    }

    public Refund add(Refund e) {
        validate(e);
        return dao.insert(e);
    }

    public Refund getById(Long id) {
        return dao.findById(id)
                .orElseThrow(() -> new BusinessException("Refund not found: " + id));
    }

    public List<Refund> getAll() {
        return dao.findAll();
    }

    public void modify(Refund e) {
        validate(e);
        if (!dao.update(e)) {
            throw new BusinessException("Refund not found for update");
        }
    }

    public void remove(Long id) {
        if (!dao.deleteById(id)) {
            throw new BusinessException("Refund not found: " + id);
        }
    }

    private void validate(Refund e) {
        if (e == null) {
            throw new BusinessException("Refund is missing");
        }
        if (e.getPaymentId() == null) {
            throw new BusinessException("payment_id is required");
        }
        if (e.getAmountPaise() == null) {
            throw new BusinessException("amount_paise is required");
        }
    }
}
