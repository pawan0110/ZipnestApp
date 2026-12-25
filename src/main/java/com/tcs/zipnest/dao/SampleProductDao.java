package com.tcs.zipnest.dao;

import com.tcs.zipnest.entity.SampleProduct;
import java.util.List;
import java.util.Optional;

public interface SampleProductDao extends CrudDao<SampleProduct, Long> {
    /** Create */
    @Override
    SampleProduct insert(SampleProduct entity);

    /** Read one */
    @Override
    Optional<SampleProduct> findById(Long id);

    /** Read all */
    @Override
    List<SampleProduct> findAll();

    /** Update */
    @Override
    boolean update(SampleProduct entity);

    /** Delete */
    @Override
    boolean deleteById(Long id);
}
