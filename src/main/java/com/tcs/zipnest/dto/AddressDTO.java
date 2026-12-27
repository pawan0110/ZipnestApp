package com.tcs.zipnest.dto;

import com.tcs.zipnest.enums.AddressLabel;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public record AddressDTO(
        Long id,
        Long customerId,
        AddressLabel label,
        String fullName,
        String mobile,
        String houseNo,
        String street,
        String landmark,
        BigDecimal latitude,
        BigDecimal longitude,
        Boolean isDefault,
        Boolean isDeleted,
        OffsetDateTime createdAt) {
}
