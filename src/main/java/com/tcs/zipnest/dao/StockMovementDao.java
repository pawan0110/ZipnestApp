package com.tcs.zipnest.dao;

import com.tcs.zipnest.entity.StockMovement;
import java.util.List;
import java.util.Optional;

public interface StockMovementDao extends CrudDao<StockMovement, Long> {
    /** Create */
    @Override
    StockMovement insert(StockMovement entity);

    /** Read one */
    @Override
    Optional<StockMovement> findById(Long id);

    /** Read all */
    @Override
    List<StockMovement> findAll();

    /** Update */
    @Override
    boolean update(StockMovement entity);

    /** Delete */
    @Override
    boolean deleteById(Long id);
}
