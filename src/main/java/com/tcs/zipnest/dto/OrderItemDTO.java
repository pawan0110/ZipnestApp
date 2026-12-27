package com.tcs.zipnest.dto;

public record OrderItemDTO(
        Long id,
        Long orderId,
        Long productId,
        Long batchId,
        String productName,
        Integer quantity,
        Long mrpPaise,
        Integer discountPct,
        Long unitPricePaise,
        Long lineTotalPaise) {
}
