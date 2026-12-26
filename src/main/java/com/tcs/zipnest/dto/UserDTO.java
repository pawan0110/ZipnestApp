package com.tcs.zipnest.dto;

import com.tcs.zipnest.enums.UserRole;
import com.tcs.zipnest.enums.UserStatus;

public record UserDTO(Long id, String fullName, String email, String mobile,
                      UserRole role, UserStatus status) {
}