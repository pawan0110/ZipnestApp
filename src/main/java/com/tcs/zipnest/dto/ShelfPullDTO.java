package com.tcs.zipnest.dto;

import com.tcs.zipnest.enums.ShelfPullAction;
import com.tcs.zipnest.enums.ShelfPullReason;
import com.tcs.zipnest.enums.ShelfPullStatus;
import java.time.OffsetDateTime;

public record ShelfPullDTO(
        Long id,
        Long batchId,
        Integer quantity,
        ShelfPullReason reason,
        ShelfPullAction action,
        ShelfPullStatus status,
        Long requestedBy,
        OffsetDateTime requestedAt,
        Long decidedBy,
        OffsetDateTime decidedAt,
        String rejectReason,
        OffsetDateTime completedAt,
        String referenceNo,
        String notes) {
}
