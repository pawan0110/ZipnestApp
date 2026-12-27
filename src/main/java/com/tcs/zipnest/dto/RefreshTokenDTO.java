package com.tcs.zipnest.dto;

import java.time.OffsetDateTime;

public record RefreshTokenDTO(
        Long id,
        Long userId,
        OffsetDateTime expiresAt,
        OffsetDateTime revokedAt,
        OffsetDateTime createdAt) {
}
