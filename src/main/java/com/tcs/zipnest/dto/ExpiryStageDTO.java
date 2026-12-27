package com.tcs.zipnest.dto;

import com.tcs.zipnest.enums.ExpiryStageCode;
import java.math.BigDecimal;

public record ExpiryStageDTO(
        ExpiryStageCode code,
        BigDecimal minUsedPct,
        Integer discountPct,
        Short sortOrder) {
}
