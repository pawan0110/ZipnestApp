package com.tcs.zipnest.bo;

import java.util.List;
import com.tcs.zipnest.dao.OrderDao;
import com.tcs.zipnest.entity.Order;
import com.tcs.zipnest.exception.BusinessException;

/** Business rules for "orders". Check the data here, then call the DAO. */
public class OrderBO {
    private final OrderDao dao;

    public OrderBO(OrderDao dao) {
        this.dao = dao;
    }

    public Order add(Order e) {
        validate(e);
        return dao.insert(e);
    }

    public Order getById(Long id) {
        return dao.findById(id)
                .orElseThrow(() -> new BusinessException("Order not found: " + id));
    }

    public List<Order> getAll() {
        return dao.findAll();
    }

    public void modify(Order e) {
        validate(e);
        if (!dao.update(e)) {
            throw new BusinessException("Order not found for update");
        }
    }

    public void remove(Long id) {
        if (!dao.deleteById(id)) {
            throw new BusinessException("Order not found: " + id);
        }
    }

    private void validate(Order e) {
        if (e == null) {
            throw new BusinessException("Order is missing");
        }
        if (e.getOrderNo() == null || e.getOrderNo().isBlank()) {
            throw new BusinessException("order_no is required");
        }
        if (e.getIdempotencyKey() == null || e.getIdempotencyKey().isBlank()) {
            throw new BusinessException("idempotency_key is required");
        }
        if (e.getCustomerId() == null) {
            throw new BusinessException("customer_id is required");
        }
        if (e.getDarkStoreId() == null) {
            throw new BusinessException("dark_store_id is required");
        }
        if (e.getAddressId() == null) {
            throw new BusinessException("address_id is required");
        }
        if (e.getDeliveryAddress() == null || e.getDeliveryAddress().isBlank()) {
            throw new BusinessException("delivery_address is required");
        }
        if (e.getDistanceKm() == null) {
            throw new BusinessException("distance_km is required");
        }
        if (e.getEtaMinutes() == null) {
            throw new BusinessException("eta_minutes is required");
        }
        if (e.getMrpTotalPaise() == null) {
            throw new BusinessException("mrp_total_paise is required");
        }
        if (e.getPayablePaise() == null) {
            throw new BusinessException("payable_paise is required");
        }
    }
}
