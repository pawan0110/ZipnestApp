package com.tcs.zipnest.dao;

import com.tcs.zipnest.entity.DarkStore;
import java.util.List;
import java.util.Optional;

public interface DarkStoreDao extends CrudDao<DarkStore, Long> {
    /** Create */
    @Override
    DarkStore insert(DarkStore entity);

    /** Read one */
    @Override
    Optional<DarkStore> findById(Long id);

    /** Read all */
    @Override
    List<DarkStore> findAll();

    /** Update */
    @Override
    boolean update(DarkStore entity);

    /** Delete */
    @Override
    boolean deleteById(Long id);
}
