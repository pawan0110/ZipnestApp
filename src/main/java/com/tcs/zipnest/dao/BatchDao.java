package com.tcs.zipnest.dao;

import com.tcs.zipnest.entity.Batch;
import java.util.List;
import java.util.Optional;

public interface BatchDao extends CrudDao<Batch, Long> {
    /** Create */
    @Override
    Batch insert(Batch entity);

    /** Read one */
    @Override
    Optional<Batch> findById(Long id);

    /** Read all */
    @Override
    List<Batch> findAll();

    /** Update */
    @Override
    boolean update(Batch entity);

    /** Delete */
    @Override
    boolean deleteById(Long id);
}
