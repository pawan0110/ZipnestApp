package com.tcs.zipnest.dao;

import com.tcs.zipnest.entity.Product;
import java.util.List;
import java.util.Optional;

public interface ProductDao extends CrudDao<Product, Long> {
    /** Create */
    @Override
    Product insert(Product entity);

    /** Read one */
    @Override
    Optional<Product> findById(Long id);

    /** Read all */
    @Override
    List<Product> findAll();

    /** Update */
    @Override
    boolean update(Product entity);

    /** Delete */
    @Override
    boolean deleteById(Long id);
}
