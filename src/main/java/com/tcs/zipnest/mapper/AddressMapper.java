package com.tcs.zipnest.mapper;

import com.tcs.zipnest.dto.AddressDTO;
import com.tcs.zipnest.entity.Address;

public class AddressMapper {

    public static AddressDTO toDto(Address e) {
        return new AddressDTO(
                e.getId(),
                e.getCustomerId(),
                e.getLabel(),
                e.getFullName(),
                e.getMobile(),
                e.getHouseNo(),
                e.getStreet(),
                e.getLandmark(),
                e.getLatitude(),
                e.getLongitude(),
                e.getIsDefault(),
                e.getIsDeleted(),
                e.getCreatedAt());
    }

    public static Address toEntity(AddressDTO d) {
        Address e = new Address();
        e.setId(d.id());
        e.setCustomerId(d.customerId());
        e.setLabel(d.label());
        e.setFullName(d.fullName());
        e.setMobile(d.mobile());
        e.setHouseNo(d.houseNo());
        e.setStreet(d.street());
        e.setLandmark(d.landmark());
        e.setLatitude(d.latitude());
        e.setLongitude(d.longitude());
        e.setIsDefault(d.isDefault());
        e.setIsDeleted(d.isDeleted());
        e.setCreatedAt(d.createdAt());
        return e;
    }
}
