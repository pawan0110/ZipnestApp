package com.tcs.zipnest.bo;

import java.util.List;
import com.tcs.zipnest.dao.UserDao;
import com.tcs.zipnest.entity.User;
import com.tcs.zipnest.exception.BusinessException;

/** Business rules for "users". Check the data here, then call the DAO. */
public class UserBO {
    private final UserDao dao;

    public UserBO(UserDao dao) {
        this.dao = dao;
    }

    public User add(User e) {
        validate(e);
        return dao.insert(e);
    }

    public User getById(Long id) {
        return dao.findById(id)
                .orElseThrow(() -> new BusinessException("User not found: " + id));
    }

    public List<User> getAll() {
        return dao.findAll();
    }

    public void modify(User e) {
        validate(e);
        if (!dao.update(e)) {
            throw new BusinessException("User not found for update");
        }
    }

    public void remove(Long id) {
        if (!dao.deleteById(id)) {
            throw new BusinessException("User not found: " + id);
        }
    }

    private void validate(User e) {
        if (e == null) {
            throw new BusinessException("User is missing");
        }
        if (e.getFullName() == null || e.getFullName().isBlank()) {
            throw new BusinessException("full_name is required");
        }
        if (e.getEmail() == null || e.getEmail().isBlank()) {
            throw new BusinessException("email is required");
        }
        if (e.getMobile() == null || e.getMobile().isBlank()) {
            throw new BusinessException("mobile is required");
        }
        if (e.getPasswordHash() == null || e.getPasswordHash().isBlank()) {
            throw new BusinessException("password_hash is required");
        }
        if (e.getRole() == null) {
            throw new BusinessException("role is required");
        }
    }
}
