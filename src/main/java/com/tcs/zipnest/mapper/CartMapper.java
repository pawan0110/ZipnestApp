package com.tcs.zipnest.mapper;

import com.tcs.zipnest.dto.CartDTO;
import com.tcs.zipnest.entity.Cart;

public class CartMapper {

    public static CartDTO toDto(Cart e) {
        return new CartDTO(
                e.getId(),
                e.getCustomerId(),
                e.getDarkStoreId(),
                e.getUpdatedAt());
    }

    public static Cart toEntity(CartDTO d) {
        Cart e = new Cart();
        e.setId(d.id());
        e.setCustomerId(d.customerId());
        e.setDarkStoreId(d.darkStoreId());
        e.setUpdatedAt(d.updatedAt());
        return e;
    }
}
