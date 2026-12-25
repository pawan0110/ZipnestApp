package com.tcs.zipnest.dao;

import com.tcs.zipnest.entity.RefreshToken;
import java.util.List;
import java.util.Optional;

public interface RefreshTokenDao extends CrudDao<RefreshToken, Long> {
    /** Create */
    @Override
    RefreshToken insert(RefreshToken entity);

    /** Read one */
    @Override
    Optional<RefreshToken> findById(Long id);

    /** Read all */
    @Override
    List<RefreshToken> findAll();

    /** Update */
    @Override
    boolean update(RefreshToken entity);

    /** Delete */
    @Override
    boolean deleteById(Long id);
}
