package com.tcs.zipnest.bo;

import java.util.List;
import com.tcs.zipnest.dao.NotificationDao;
import com.tcs.zipnest.entity.Notification;
import com.tcs.zipnest.exception.BusinessException;

/** Business rules for "notification". Check the data here, then call the DAO. */
public class NotificationBO {
    private final NotificationDao dao;

    public NotificationBO(NotificationDao dao) {
        this.dao = dao;
    }

    public Notification add(Notification e) {
        validate(e);
        return dao.insert(e);
    }

    public Notification getById(Long id) {
        return dao.findById(id)
                .orElseThrow(() -> new BusinessException("Notification not found: " + id));
    }

    public List<Notification> getAll() {
        return dao.findAll();
    }

    public void modify(Notification e) {
        validate(e);
        if (!dao.update(e)) {
            throw new BusinessException("Notification not found for update");
        }
    }

    public void remove(Long id) {
        if (!dao.deleteById(id)) {
            throw new BusinessException("Notification not found: " + id);
        }
    }

    private void validate(Notification e) {
        if (e == null) {
            throw new BusinessException("Notification is missing");
        }
        if (e.getUserId() == null) {
            throw new BusinessException("user_id is required");
        }
        if (e.getType() == null) {
            throw new BusinessException("type is required");
        }
        if (e.getTitle() == null || e.getTitle().isBlank()) {
            throw new BusinessException("title is required");
        }
        if (e.getMessage() == null || e.getMessage().isBlank()) {
            throw new BusinessException("message is required");
        }
    }
}
