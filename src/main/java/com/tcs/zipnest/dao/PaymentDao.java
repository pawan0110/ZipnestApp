package com.tcs.zipnest.dao;

import com.tcs.zipnest.entity.Payment;
import java.util.List;
import java.util.Optional;

public interface PaymentDao extends CrudDao<Payment, Long> {
    /** Create */
    @Override
    Payment insert(Payment entity);

    /** Read one */
    @Override
    Optional<Payment> findById(Long id);

    /** Read all */
    @Override
    List<Payment> findAll();

    /** Update */
    @Override
    boolean update(Payment entity);

    /** Delete */
    @Override
    boolean deleteById(Long id);
}
