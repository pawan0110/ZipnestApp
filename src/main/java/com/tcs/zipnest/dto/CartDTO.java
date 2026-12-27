package com.tcs.zipnest.dto;

import java.time.OffsetDateTime;

public record CartDTO(
        Long id,
        Long customerId,
        Long darkStoreId,
        OffsetDateTime updatedAt) {
}
