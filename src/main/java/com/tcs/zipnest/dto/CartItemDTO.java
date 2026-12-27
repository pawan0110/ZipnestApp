package com.tcs.zipnest.dto;

public record CartItemDTO(
        Long id,
        Long cartId,
        Long productId,
        Integer quantity) {
}
