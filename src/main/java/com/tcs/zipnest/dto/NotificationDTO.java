package com.tcs.zipnest.dto;

import com.tcs.zipnest.enums.NotificationType;
import java.time.OffsetDateTime;

public record NotificationDTO(
        Long id,
        Long userId,
        NotificationType type,
        String title,
        String message,
        String linkUrl,
        String dedupeKey,
        Boolean isRead,
        OffsetDateTime createdAt) {
}
