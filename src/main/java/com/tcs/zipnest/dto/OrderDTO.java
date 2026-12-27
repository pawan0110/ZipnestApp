package com.tcs.zipnest.dto;

import com.tcs.zipnest.enums.OrderStatus;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public record OrderDTO(
        Long id,
        String orderNo,
        String idempotencyKey,
        Long customerId,
        Long darkStoreId,
        Long addressId,
        String deliveryAddress,
        BigDecimal distanceKm,
        Short etaMinutes,
        OrderStatus status,
        Long mrpTotalPaise,
        Long offerDiscountPaise,
        Long deliveryFeePaise,
        Long payablePaise,
        OffsetDateTime placedAt,
        OffsetDateTime deliveredAt,
        OffsetDateTime cancelledAt,
        String cancelReason) {
}
