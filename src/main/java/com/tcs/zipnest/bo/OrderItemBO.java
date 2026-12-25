package com.tcs.zipnest.bo;

import java.util.List;
import com.tcs.zipnest.dao.OrderItemDao;
import com.tcs.zipnest.entity.OrderItem;
import com.tcs.zipnest.exception.BusinessException;

/** Business rules for "order_item". Check the data here, then call the DAO. */
public class OrderItemBO {
    private final OrderItemDao dao;

    public OrderItemBO(OrderItemDao dao) {
        this.dao = dao;
    }

    public OrderItem add(OrderItem e) {
        validate(e);
        return dao.insert(e);
    }

    public OrderItem getById(Long id) {
        return dao.findById(id)
                .orElseThrow(() -> new BusinessException("OrderItem not found: " + id));
    }

    public List<OrderItem> getAll() {
        return dao.findAll();
    }

    public void modify(OrderItem e) {
        validate(e);
        if (!dao.update(e)) {
            throw new BusinessException("OrderItem not found for update");
        }
    }

    public void remove(Long id) {
        if (!dao.deleteById(id)) {
            throw new BusinessException("OrderItem not found: " + id);
        }
    }

    private void validate(OrderItem e) {
        if (e == null) {
            throw new BusinessException("OrderItem is missing");
        }
        if (e.getOrderId() == null) {
            throw new BusinessException("order_id is required");
        }
        if (e.getProductId() == null) {
            throw new BusinessException("product_id is required");
        }
        if (e.getBatchId() == null) {
            throw new BusinessException("batch_id is required");
        }
        if (e.getProductName() == null || e.getProductName().isBlank()) {
            throw new BusinessException("product_name is required");
        }
        if (e.getQuantity() == null) {
            throw new BusinessException("quantity is required");
        }
        if (e.getMrpPaise() == null) {
            throw new BusinessException("mrp_paise is required");
        }
        if (e.getUnitPricePaise() == null) {
            throw new BusinessException("unit_price_paise is required");
        }
        if (e.getLineTotalPaise() == null) {
            throw new BusinessException("line_total_paise is required");
        }
    }
}
