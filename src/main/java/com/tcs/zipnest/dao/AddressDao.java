package com.tcs.zipnest.dao;

import com.tcs.zipnest.entity.Address;
import java.util.List;
import java.util.Optional;

public interface AddressDao extends CrudDao<Address, Long> {
    /** Create */
    @Override
    Address insert(Address entity);

    /** Read one */
    @Override
    Optional<Address> findById(Long id);

    /** Read all */
    @Override
    List<Address> findAll();

    /** Update */
    @Override
    boolean update(Address entity);

    /** Delete */
    @Override
    boolean deleteById(Long id);
}
