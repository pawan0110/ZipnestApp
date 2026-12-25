package com.tcs.zipnest.dao;

import com.tcs.zipnest.entity.Cart;
import java.util.List;
import java.util.Optional;

public interface CartDao extends CrudDao<Cart, Long> {
    /** Create */
    @Override
    Cart insert(Cart entity);

    /** Read one */
    @Override
    Optional<Cart> findById(Long id);

    /** Read all */
    @Override
    List<Cart> findAll();

    /** Update */
    @Override
    boolean update(Cart entity);

    /** Delete */
    @Override
    boolean deleteById(Long id);
}
