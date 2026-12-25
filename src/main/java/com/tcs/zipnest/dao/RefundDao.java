package com.tcs.zipnest.dao;

import com.tcs.zipnest.entity.Refund;
import java.util.List;
import java.util.Optional;

public interface RefundDao extends CrudDao<Refund, Long> {
    /** Create */
    @Override
    Refund insert(Refund entity);

    /** Read one */
    @Override
    Optional<Refund> findById(Long id);

    /** Read all */
    @Override
    List<Refund> findAll();

    /** Update */
    @Override
    boolean update(Refund entity);

    /** Delete */
    @Override
    boolean deleteById(Long id);
}
