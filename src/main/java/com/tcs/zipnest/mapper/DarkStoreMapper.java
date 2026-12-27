package com.tcs.zipnest.mapper;

import com.tcs.zipnest.dto.DarkStoreDTO;
import com.tcs.zipnest.entity.DarkStore;

public class DarkStoreMapper {

    public static DarkStoreDTO toDto(DarkStore e) {
        return new DarkStoreDTO(
                e.getId(),
                e.getCode(),
                e.getName(),
                e.getAdminId(),
                e.getAddressLine(),
                e.getCity(),
                e.getLatitude(),
                e.getLongitude(),
                e.getServiceRadiusKm(),
                e.getContactPhone(),
                e.getOpensAt(),
                e.getClosesAt(),
                e.getStatus(),
                e.getCreatedAt());
    }

    public static DarkStore toEntity(DarkStoreDTO d) {
        DarkStore e = new DarkStore();
        e.setId(d.id());
        e.setCode(d.code());
        e.setName(d.name());
        e.setAdminId(d.adminId());
        e.setAddressLine(d.addressLine());
        e.setCity(d.city());
        e.setLatitude(d.latitude());
        e.setLongitude(d.longitude());
        e.setServiceRadiusKm(d.serviceRadiusKm());
        e.setContactPhone(d.contactPhone());
        e.setOpensAt(d.opensAt());
        e.setClosesAt(d.closesAt());
        e.setStatus(d.status());
        e.setCreatedAt(d.createdAt());
        return e;
    }
}
