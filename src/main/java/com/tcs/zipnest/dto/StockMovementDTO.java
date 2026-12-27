package com.tcs.zipnest.dto;

import com.tcs.zipnest.enums.StockMovementType;
import java.time.OffsetDateTime;

public record StockMovementDTO(
        Long id,
        Long batchId,
        StockMovementType type,
        Integer quantity,
        Long orderItemId,
        Long shelfPullId,
        Long createdBy,
        String note,
        OffsetDateTime createdAt) {
}
