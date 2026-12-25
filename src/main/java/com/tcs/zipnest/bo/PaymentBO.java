package com.tcs.zipnest.bo;

import java.util.List;
import com.tcs.zipnest.dao.PaymentDao;
import com.tcs.zipnest.entity.Payment;
import com.tcs.zipnest.exception.BusinessException;

/** Business rules for "payment". Check the data here, then call the DAO. */
public class PaymentBO {
    private final PaymentDao dao;

    public PaymentBO(PaymentDao dao) {
        this.dao = dao;
    }

    public Payment add(Payment e) {
        validate(e);
        return dao.insert(e);
    }

    public Payment getById(Long id) {
        return dao.findById(id)
                .orElseThrow(() -> new BusinessException("Payment not found: " + id));
    }

    public List<Payment> getAll() {
        return dao.findAll();
    }

    public void modify(Payment e) {
        validate(e);
        if (!dao.update(e)) {
            throw new BusinessException("Payment not found for update");
        }
    }

    public void remove(Long id) {
        if (!dao.deleteById(id)) {
            throw new BusinessException("Payment not found: " + id);
        }
    }

    private void validate(Payment e) {
        if (e == null) {
            throw new BusinessException("Payment is missing");
        }
        if (e.getOrderId() == null) {
            throw new BusinessException("order_id is required");
        }
        if (e.getMethod() == null) {
            throw new BusinessException("method is required");
        }
        if (e.getAmountPaise() == null) {
            throw new BusinessException("amount_paise is required");
        }
    }
}
