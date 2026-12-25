package com.tcs.zipnest.dao;

import com.tcs.zipnest.entity.Category;
import java.util.List;
import java.util.Optional;

public interface CategoryDao extends CrudDao<Category, Long> {
    /** Create */
    @Override
    Category insert(Category entity);

    /** Read one */
    @Override
    Optional<Category> findById(Long id);

    /** Read all */
    @Override
    List<Category> findAll();

    /** Update */
    @Override
    boolean update(Category entity);

    /** Delete */
    @Override
    boolean deleteById(Long id);
}
