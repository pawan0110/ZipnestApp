package com.tcs.zipnest.dao;

import com.tcs.zipnest.entity.CartItem;
import java.util.List;
import java.util.Optional;

public interface CartItemDao extends CrudDao<CartItem, Long> {
    /** Create */
    @Override
    CartItem insert(CartItem entity);

    /** Read one */
    @Override
    Optional<CartItem> findById(Long id);

    /** Read all */
    @Override
    List<CartItem> findAll();

    /** Update */
    @Override
    boolean update(CartItem entity);

    /** Delete */
    @Override
    boolean deleteById(Long id);
}
