package com.tcs.zipnest.dto;

import com.tcs.zipnest.enums.DarkStoreStatus;
import java.math.BigDecimal;
import java.time.LocalTime;
import java.time.OffsetDateTime;

public record DarkStoreDTO(
        Long id,
        String code,
        String name,
        Long adminId,
        String addressLine,
        String city,
        BigDecimal latitude,
        BigDecimal longitude,
        BigDecimal serviceRadiusKm,
        String contactPhone,
        LocalTime opensAt,
        LocalTime closesAt,
        DarkStoreStatus status,
        OffsetDateTime createdAt) {
}
