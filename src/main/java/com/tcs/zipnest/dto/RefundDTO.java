package com.tcs.zipnest.dto;

import com.tcs.zipnest.enums.RefundStatus;
import java.time.OffsetDateTime;

public record RefundDTO(
        Long id,
        Long paymentId,
        Long amountPaise,
        String reason,
        RefundStatus status,
        OffsetDateTime createdAt,
        OffsetDateTime completedAt) {
}
