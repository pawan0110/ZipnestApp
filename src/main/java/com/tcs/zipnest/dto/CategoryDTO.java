package com.tcs.zipnest.dto;

public record CategoryDTO(
        Long id,
        String name,
        Short sortOrder,
        Boolean isActive) {
}
