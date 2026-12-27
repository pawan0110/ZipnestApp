package com.tcs.zipnest.mapper;

import com.tcs.zipnest.dto.CustomerDTO;
import com.tcs.zipnest.entity.Customer;

public class CustomerMapper {

    public static CustomerDTO toDto(Customer e) {
        return new CustomerDTO(
                e.getUserId(),
                e.getDateOfBirth(),
                e.getGender(),
                e.getProfilePhotoUrl());
    }

    public static Customer toEntity(CustomerDTO d) {
        Customer e = new Customer();
        e.setUserId(d.userId());
        e.setDateOfBirth(d.dateOfBirth());
        e.setGender(d.gender());
        e.setProfilePhotoUrl(d.profilePhotoUrl());
        return e;
    }
}
