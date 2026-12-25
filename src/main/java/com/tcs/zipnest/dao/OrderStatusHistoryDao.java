package com.tcs.zipnest.dao;

import com.tcs.zipnest.entity.OrderStatusHistory;
import java.util.List;
import java.util.Optional;

public interface OrderStatusHistoryDao extends CrudDao<OrderStatusHistory, Long> {
    /** Create */
    @Override
    OrderStatusHistory insert(OrderStatusHistory entity);

    /** Read one */
    @Override
    Optional<OrderStatusHistory> findById(Long id);

    /** Read all */
    @Override
    List<OrderStatusHistory> findAll();

    /** Update */
    @Override
    boolean update(OrderStatusHistory entity);

    /** Delete */
    @Override
    boolean deleteById(Long id);
}
