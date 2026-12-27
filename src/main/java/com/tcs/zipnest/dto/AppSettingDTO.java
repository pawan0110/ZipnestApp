package com.tcs.zipnest.dto;

import java.time.OffsetDateTime;

public record AppSettingDTO(
        String settingKey,
        String settingValue,
        String description,
        OffsetDateTime updatedAt) {
}
