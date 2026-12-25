package com.tcs.zipnest.dao;

import java.util.List;
import java.util.Optional;

public interface CrudDao<T, ID> {
    /** Inserts the row and fills the generated id and database defaults into the entity. */
    T insert(T entity);
    Optional<T> findById(ID id);
    List<T> findAll();
    /** Returns false when no row has this id. */
    boolean update(T entity);
    boolean deleteById(ID id);
}
