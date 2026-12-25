package com.tcs.zipnest.bo;

import java.util.List;
import com.tcs.zipnest.dao.AddressDao;
import com.tcs.zipnest.entity.Address;
import com.tcs.zipnest.exception.BusinessException;

/** Business rules for "address". Check the data here, then call the DAO. */
public class AddressBO {
    private final AddressDao dao;

    public AddressBO(AddressDao dao) {
        this.dao = dao;
    }

    public Address add(Address e) {
        validate(e);
        return dao.insert(e);
    }

    public Address getById(Long id) {
        return dao.findById(id)
                .orElseThrow(() -> new BusinessException("Address not found: " + id));
    }

    public List<Address> getAll() {
        return dao.findAll();
    }

    public void modify(Address e) {
        validate(e);
        if (!dao.update(e)) {
            throw new BusinessException("Address not found for update");
        }
    }

    public void remove(Long id) {
        if (!dao.deleteById(id)) {
            throw new BusinessException("Address not found: " + id);
        }
    }

    private void validate(Address e) {
        if (e == null) {
            throw new BusinessException("Address is missing");
        }
        if (e.getCustomerId() == null) {
            throw new BusinessException("customer_id is required");
        }
        if (e.getFullName() == null || e.getFullName().isBlank()) {
            throw new BusinessException("full_name is required");
        }
        if (e.getMobile() == null || e.getMobile().isBlank()) {
            throw new BusinessException("mobile is required");
        }
        if (e.getHouseNo() == null || e.getHouseNo().isBlank()) {
            throw new BusinessException("house_no is required");
        }
        if (e.getStreet() == null || e.getStreet().isBlank()) {
            throw new BusinessException("street is required");
        }
        if (e.getLatitude() == null) {
            throw new BusinessException("latitude is required");
        }
        if (e.getLongitude() == null) {
            throw new BusinessException("longitude is required");
        }
    }
}
