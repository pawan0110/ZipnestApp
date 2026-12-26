package com.tcs.zipnest.mapper;

import com.tcs.zipnest.dto.UserDTO;
import com.tcs.zipnest.entity.User;

public class UserMapper {

    public static UserDTO toDto(User u) {
        return new UserDTO(u.getId(), u.getFullName(), u.getEmail(),
                u.getMobile(), u.getRole(), u.getStatus());
    }

    public static User toEntity(UserDTO d) {
        User u = new User();
        u.setId(d.id());
        u.setFullName(d.fullName());
        u.setEmail(d.email());
        u.setMobile(d.mobile());
        u.setRole(d.role());
        u.setStatus(d.status());
        return u;
    }
}