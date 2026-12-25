package com.tcs.zipnest.dao;

import com.tcs.zipnest.entity.Offer;
import java.util.List;
import java.util.Optional;

public interface OfferDao extends CrudDao<Offer, Long> {
    /** Create */
    @Override
    Offer insert(Offer entity);

    /** Read one */
    @Override
    Optional<Offer> findById(Long id);

    /** Read all */
    @Override
    List<Offer> findAll();

    /** Update */
    @Override
    boolean update(Offer entity);

    /** Delete */
    @Override
    boolean deleteById(Long id);
}
