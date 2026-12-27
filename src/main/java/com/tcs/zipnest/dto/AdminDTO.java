package com.tcs.zipnest.dto;

public record AdminDTO(
        Long userId,
        String adminCode,
        String designation,
        String officePhone) {
}
