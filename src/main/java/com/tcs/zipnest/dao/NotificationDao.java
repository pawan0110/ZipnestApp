package com.tcs.zipnest.dao;

import com.tcs.zipnest.entity.Notification;
import java.util.List;
import java.util.Optional;

public interface NotificationDao extends CrudDao<Notification, Long> {
    /** Create */
    @Override
    Notification insert(Notification entity);

    /** Read one */
    @Override
    Optional<Notification> findById(Long id);

    /** Read all */
    @Override
    List<Notification> findAll();

    /** Update */
    @Override
    boolean update(Notification entity);

    /** Delete */
    @Override
    boolean deleteById(Long id);
}
