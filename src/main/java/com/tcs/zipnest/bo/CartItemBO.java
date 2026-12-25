package com.tcs.zipnest.bo;

import java.util.List;
import com.tcs.zipnest.dao.CartItemDao;
import com.tcs.zipnest.entity.CartItem;
import com.tcs.zipnest.exception.BusinessException;

/** Business rules for "cart_item". Check the data here, then call the DAO. */
public class CartItemBO {
    private final CartItemDao dao;

    public CartItemBO(CartItemDao dao) {
        this.dao = dao;
    }

    public CartItem add(CartItem e) {
        validate(e);
        return dao.insert(e);
    }

    public CartItem getById(Long id) {
        return dao.findById(id)
                .orElseThrow(() -> new BusinessException("CartItem not found: " + id));
    }

    public List<CartItem> getAll() {
        return dao.findAll();
    }

    public void modify(CartItem e) {
        validate(e);
        if (!dao.update(e)) {
            throw new BusinessException("CartItem not found for update");
        }
    }

    public void remove(Long id) {
        if (!dao.deleteById(id)) {
            throw new BusinessException("CartItem not found: " + id);
        }
    }

    private void validate(CartItem e) {
        if (e == null) {
            throw new BusinessException("CartItem is missing");
        }
        if (e.getCartId() == null) {
            throw new BusinessException("cart_id is required");
        }
        if (e.getProductId() == null) {
            throw new BusinessException("product_id is required");
        }
        if (e.getQuantity() == null) {
            throw new BusinessException("quantity is required");
        }
    }
}
