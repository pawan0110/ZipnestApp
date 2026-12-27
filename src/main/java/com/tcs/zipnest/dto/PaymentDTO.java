package com.tcs.zipnest.dto;

import com.tcs.zipnest.enums.PaymentMethod;
import com.tcs.zipnest.enums.PaymentStatus;
import java.time.OffsetDateTime;

public record PaymentDTO(
        Long id,
        Long orderId,
        PaymentMethod method,
        PaymentStatus status,
        Long amountPaise,
        String gatewayRef,
        String failureReason,
        OffsetDateTime createdAt,
        OffsetDateTime updatedAt) {
}
