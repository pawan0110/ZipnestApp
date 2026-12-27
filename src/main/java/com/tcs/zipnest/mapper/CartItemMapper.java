package com.tcs.zipnest.mapper;

import com.tcs.zipnest.dto.CartItemDTO;
import com.tcs.zipnest.entity.CartItem;

public class CartItemMapper {

    public static CartItemDTO toDto(CartItem e) {
        return new CartItemDTO(
                e.getId(),
                e.getCartId(),
                e.getProductId(),
                e.getQuantity());
    }

    public static CartItem toEntity(CartItemDTO d) {
        CartItem e = new CartItem();
        e.setId(d.id());
        e.setCartId(d.cartId());
        e.setProductId(d.productId());
        e.setQuantity(d.quantity());
        return e;
    }
}
