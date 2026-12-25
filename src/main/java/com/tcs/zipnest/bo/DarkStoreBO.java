package com.tcs.zipnest.bo;

import java.util.List;
import com.tcs.zipnest.dao.DarkStoreDao;
import com.tcs.zipnest.entity.DarkStore;
import com.tcs.zipnest.exception.BusinessException;

/** Business rules for "dark_store". Check the data here, then call the DAO. */
public class DarkStoreBO {
    private final DarkStoreDao dao;

    public DarkStoreBO(DarkStoreDao dao) {
        this.dao = dao;
    }

    public DarkStore add(DarkStore e) {
        validate(e);
        return dao.insert(e);
    }

    public DarkStore getById(Long id) {
        return dao.findById(id)
                .orElseThrow(() -> new BusinessException("DarkStore not found: " + id));
    }

    public List<DarkStore> getAll() {
        return dao.findAll();
    }

    public void modify(DarkStore e) {
        validate(e);
        if (!dao.update(e)) {
            throw new BusinessException("DarkStore not found for update");
        }
    }

    public void remove(Long id) {
        if (!dao.deleteById(id)) {
            throw new BusinessException("DarkStore not found: " + id);
        }
    }

    private void validate(DarkStore e) {
        if (e == null) {
            throw new BusinessException("DarkStore is missing");
        }
        if (e.getCode() == null || e.getCode().isBlank()) {
            throw new BusinessException("code is required");
        }
        if (e.getName() == null || e.getName().isBlank()) {
            throw new BusinessException("name is required");
        }
        if (e.getAdminId() == null) {
            throw new BusinessException("admin_id is required");
        }
        if (e.getAddressLine() == null || e.getAddressLine().isBlank()) {
            throw new BusinessException("address_line is required");
        }
        if (e.getCity() == null || e.getCity().isBlank()) {
            throw new BusinessException("city is required");
        }
        if (e.getLatitude() == null) {
            throw new BusinessException("latitude is required");
        }
        if (e.getLongitude() == null) {
            throw new BusinessException("longitude is required");
        }
    }
}
