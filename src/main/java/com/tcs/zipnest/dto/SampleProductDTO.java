package com.tcs.zipnest.dto;

import java.time.OffsetDateTime;

public record SampleProductDTO(
        Long id,
        String sku,
        String name,
        Long categoryId,
        String brand,
        String sizeLabel,
        Long mrpPaise,
        Boolean isFood,
        Integer shelfLifeDays,
        String imageUrl,
        String description,
        Boolean isActive,
        Long createdBy,
        OffsetDateTime createdAt) {
}
