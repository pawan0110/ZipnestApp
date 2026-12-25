package com.tcs.zipnest.dao;

import com.tcs.zipnest.entity.User;
import java.util.List;
import java.util.Optional;

public interface UserDao extends CrudDao<User, Long> {
    /** Create */
    @Override
    User insert(User entity);

    /** Read one */
    @Override
    Optional<User> findById(Long id);

    /** Read all */
    @Override
    List<User> findAll();

    /** Update */
    @Override
    boolean update(User entity);

    /** Delete */
    @Override
    boolean deleteById(Long id);
}
