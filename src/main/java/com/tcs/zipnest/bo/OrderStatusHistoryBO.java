package com.tcs.zipnest.bo;

import java.util.List;
import com.tcs.zipnest.dao.OrderStatusHistoryDao;
import com.tcs.zipnest.entity.OrderStatusHistory;
import com.tcs.zipnest.exception.BusinessException;

/** Business rules for "order_status_history". Check the data here, then call the DAO. */
public class OrderStatusHistoryBO {
    private final OrderStatusHistoryDao dao;

    public OrderStatusHistoryBO(OrderStatusHistoryDao dao) {
        this.dao = dao;
    }

    public OrderStatusHistory add(OrderStatusHistory e) {
        validate(e);
        return dao.insert(e);
    }

    public OrderStatusHistory getById(Long id) {
        return dao.findById(id)
                .orElseThrow(() -> new BusinessException("OrderStatusHistory not found: " + id));
    }

    public List<OrderStatusHistory> getAll() {
        return dao.findAll();
    }

    public void modify(OrderStatusHistory e) {
        validate(e);
        if (!dao.update(e)) {
            throw new BusinessException("OrderStatusHistory not found for update");
        }
    }

    public void remove(Long id) {
        if (!dao.deleteById(id)) {
            throw new BusinessException("OrderStatusHistory not found: " + id);
        }
    }

    private void validate(OrderStatusHistory e) {
        if (e == null) {
            throw new BusinessException("OrderStatusHistory is missing");
        }
        if (e.getOrderId() == null) {
            throw new BusinessException("order_id is required");
        }
        if (e.getStatus() == null || e.getStatus().isBlank()) {
            throw new BusinessException("status is required");
        }
    }
}
