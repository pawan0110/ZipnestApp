package com.tcs.zipnest.mapper;

import com.tcs.zipnest.dto.RefreshTokenDTO;
import com.tcs.zipnest.entity.RefreshToken;

public class RefreshTokenMapper {

    public static RefreshTokenDTO toDto(RefreshToken e) {
        return new RefreshTokenDTO(
                e.getId(),
                e.getUserId(),
                e.getExpiresAt(),
                e.getRevokedAt(),
                e.getCreatedAt());
    }

    public static RefreshToken toEntity(RefreshTokenDTO d) {
        RefreshToken e = new RefreshToken();
        e.setId(d.id());
        e.setUserId(d.userId());
        e.setExpiresAt(d.expiresAt());
        e.setRevokedAt(d.revokedAt());
        e.setCreatedAt(d.createdAt());
        return e;
    }
}
