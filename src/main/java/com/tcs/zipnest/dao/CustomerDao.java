package com.tcs.zipnest.dao;

import com.tcs.zipnest.entity.Customer;
import java.util.List;
import java.util.Optional;

public interface CustomerDao extends CrudDao<Customer, Long> {
    /** Create */
    @Override
    Customer insert(Customer entity);

    /** Read one */
    @Override
    Optional<Customer> findById(Long id);

    /** Read all */
    @Override
    List<Customer> findAll();

    /** Update */
    @Override
    boolean update(Customer entity);

    /** Delete */
    @Override
    boolean deleteById(Long id);
}
