package com.tcs.zipnest.dto;

import com.tcs.zipnest.enums.CustomerGender;
import java.time.LocalDate;

public record CustomerDTO(
        Long userId,
        LocalDate dateOfBirth,
        CustomerGender gender,
        String profilePhotoUrl) {
}
