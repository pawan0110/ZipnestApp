package com.tcs.zipnest.dao;

import com.tcs.zipnest.entity.ShelfPull;
import java.util.List;
import java.util.Optional;

public interface ShelfPullDao extends CrudDao<ShelfPull, Long> {
    /** Create */
    @Override
    ShelfPull insert(ShelfPull entity);

    /** Read one */
    @Override
    Optional<ShelfPull> findById(Long id);

    /** Read all */
    @Override
    List<ShelfPull> findAll();

    /** Update */
    @Override
    boolean update(ShelfPull entity);

    /** Delete */
    @Override
    boolean deleteById(Long id);
}
