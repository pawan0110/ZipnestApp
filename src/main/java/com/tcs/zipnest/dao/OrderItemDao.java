package com.tcs.zipnest.dao;

import com.tcs.zipnest.entity.OrderItem;
import java.util.List;
import java.util.Optional;

public interface OrderItemDao extends CrudDao<OrderItem, Long> {
    /** Create */
    @Override
    OrderItem insert(OrderItem entity);

    /** Read one */
    @Override
    Optional<OrderItem> findById(Long id);

    /** Read all */
    @Override
    List<OrderItem> findAll();

    /** Update */
    @Override
    boolean update(OrderItem entity);

    /** Delete */
    @Override
    boolean deleteById(Long id);
}
