package com.tcs.zipnest.dto;

import java.time.OffsetDateTime;

public record OrderStatusHistoryDTO(
        Long id,
        Long orderId,
        String status,
        Long changedBy,
        String note,
        OffsetDateTime changedAt) {
}
