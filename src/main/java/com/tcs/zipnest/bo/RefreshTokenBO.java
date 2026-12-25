package com.tcs.zipnest.bo;

import java.util.List;
import com.tcs.zipnest.dao.RefreshTokenDao;
import com.tcs.zipnest.entity.RefreshToken;
import com.tcs.zipnest.exception.BusinessException;

/** Business rules for "refresh_token". Check the data here, then call the DAO. */
public class RefreshTokenBO {
    private final RefreshTokenDao dao;

    public RefreshTokenBO(RefreshTokenDao dao) {
        this.dao = dao;
    }

    public RefreshToken add(RefreshToken e) {
        validate(e);
        return dao.insert(e);
    }

    public RefreshToken getById(Long id) {
        return dao.findById(id)
                .orElseThrow(() -> new BusinessException("RefreshToken not found: " + id));
    }

    public List<RefreshToken> getAll() {
        return dao.findAll();
    }

    public void modify(RefreshToken e) {
        validate(e);
        if (!dao.update(e)) {
            throw new BusinessException("RefreshToken not found for update");
        }
    }

    public void remove(Long id) {
        if (!dao.deleteById(id)) {
            throw new BusinessException("RefreshToken not found: " + id);
        }
    }

    private void validate(RefreshToken e) {
        if (e == null) {
            throw new BusinessException("RefreshToken is missing");
        }
        if (e.getUserId() == null) {
            throw new BusinessException("user_id is required");
        }
        if (e.getTokenHash() == null || e.getTokenHash().isBlank()) {
            throw new BusinessException("token_hash is required");
        }
        if (e.getExpiresAt() == null) {
            throw new BusinessException("expires_at is required");
        }
    }
}
