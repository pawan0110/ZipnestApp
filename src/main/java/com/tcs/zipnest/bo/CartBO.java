package com.tcs.zipnest.bo;

import java.util.List;
import com.tcs.zipnest.dao.CartDao;
import com.tcs.zipnest.entity.Cart;
import com.tcs.zipnest.exception.BusinessException;

/** Business rules for "cart". Check the data here, then call the DAO. */
public class CartBO {
    private final CartDao dao;

    public CartBO(CartDao dao) {
        this.dao = dao;
    }

    public Cart add(Cart e) {
        validate(e);
        return dao.insert(e);
    }

    public Cart getById(Long id) {
        return dao.findById(id)
                .orElseThrow(() -> new BusinessException("Cart not found: " + id));
    }

    public List<Cart> getAll() {
        return dao.findAll();
    }

    public void modify(Cart e) {
        validate(e);
        if (!dao.update(e)) {
            throw new BusinessException("Cart not found for update");
        }
    }

    public void remove(Long id) {
        if (!dao.deleteById(id)) {
            throw new BusinessException("Cart not found: " + id);
        }
    }

    private void validate(Cart e) {
        if (e == null) {
            throw new BusinessException("Cart is missing");
        }
        if (e.getCustomerId() == null) {
            throw new BusinessException("customer_id is required");
        }
        if (e.getDarkStoreId() == null) {
            throw new BusinessException("dark_store_id is required");
        }
    }
}
