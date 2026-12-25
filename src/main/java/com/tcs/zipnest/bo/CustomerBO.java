package com.tcs.zipnest.bo;

import java.util.List;
import com.tcs.zipnest.dao.CustomerDao;
import com.tcs.zipnest.entity.Customer;
import com.tcs.zipnest.exception.BusinessException;

/** Business rules for "customer". Check the data here, then call the DAO. */
public class CustomerBO {
    private final CustomerDao dao;

    public CustomerBO(CustomerDao dao) {
        this.dao = dao;
    }

    public Customer add(Customer e) {
        validate(e);
        return dao.insert(e);
    }

    public Customer getById(Long id) {
        return dao.findById(id)
                .orElseThrow(() -> new BusinessException("Customer not found: " + id));
    }

    public List<Customer> getAll() {
        return dao.findAll();
    }

    public void modify(Customer e) {
        validate(e);
        if (!dao.update(e)) {
            throw new BusinessException("Customer not found for update");
        }
    }

    public void remove(Long id) {
        if (!dao.deleteById(id)) {
            throw new BusinessException("Customer not found: " + id);
        }
    }

    private void validate(Customer e) {
        if (e == null) {
            throw new BusinessException("Customer is missing");
        }
        if (e.getUserId() == null) {
            throw new BusinessException("user_id is required");
        }
    }
}
