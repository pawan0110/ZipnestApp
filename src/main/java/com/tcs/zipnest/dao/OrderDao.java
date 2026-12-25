package com.tcs.zipnest.dao;

import com.tcs.zipnest.entity.Order;
import java.util.List;
import java.util.Optional;

public interface OrderDao extends CrudDao<Order, Long> {
    /** Create */
    @Override
    Order insert(Order entity);

    /** Read one */
    @Override
    Optional<Order> findById(Long id);

    /** Read all */
    @Override
    List<Order> findAll();

    /** Update */
    @Override
    boolean update(Order entity);

    /** Delete */
    @Override
    boolean deleteById(Long id);
}
