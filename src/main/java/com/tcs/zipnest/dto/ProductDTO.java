package com.tcs.zipnest.dto;

import com.tcs.zipnest.enums.ProductStatus;
import java.time.OffsetDateTime;

public record ProductDTO(
        Long id,
        Long darkStoreId,
        Long sampleProductId,
        Long mrpPaise,
        Integer reorderLevel,
        ProductStatus status,
        Long listedBy,
        OffsetDateTime createdAt) {
}
