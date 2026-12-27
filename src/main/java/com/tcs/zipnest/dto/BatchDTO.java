package com.tcs.zipnest.dto;

import com.tcs.zipnest.enums.BatchCondition;
import java.time.LocalDate;
import java.time.OffsetDateTime;

public record BatchDTO(
        Long id,
        Long productId,
        String batchNo,
        String supplierName,
        LocalDate purchaseDate,
        LocalDate mfgDate,
        LocalDate expiryDate,
        Integer receivedQty,
        Integer availableQty,
        Integer reservedQty,
        Integer soldQty,
        Integer disposedQty,
        BatchCondition condition,
        Long receivedBy,
        OffsetDateTime createdAt) {
}
