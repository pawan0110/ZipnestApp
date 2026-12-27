package com.tcs.zipnest.dto;

import com.tcs.zipnest.enums.ExpiryStageCode;
import com.tcs.zipnest.enums.OfferStatus;
import java.time.LocalDate;
import java.time.OffsetDateTime;

public record OfferDTO(
        Long id,
        Long batchId,
        ExpiryStageCode stageCode,
        Integer discountPct,
        OfferStatus status,
        Long requestedBy,
        OffsetDateTime requestedAt,
        Long decidedBy,
        OffsetDateTime decidedAt,
        String rejectReason,
        LocalDate validUntil) {
}
