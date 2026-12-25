package com.tcs.zipnest.dao;

import com.tcs.zipnest.entity.Admin;
import java.util.List;
import java.util.Optional;

public interface AdminDao extends CrudDao<Admin, Long> {
    /** Create */
    @Override
    Admin insert(Admin entity);

    /** Read one */
    @Override
    Optional<Admin> findById(Long id);

    /** Read all */
    @Override
    List<Admin> findAll();

    /** Update */
    @Override
    boolean update(Admin entity);

    /** Delete */
    @Override
    boolean deleteById(Long id);
}
