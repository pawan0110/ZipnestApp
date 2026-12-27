package com.tcs.zipnest.mapper;

import com.tcs.zipnest.dto.SampleProductDTO;
import com.tcs.zipnest.entity.SampleProduct;

public class SampleProductMapper {

    public static SampleProductDTO toDto(SampleProduct e) {
        return new SampleProductDTO(
                e.getId(),
                e.getSku(),
                e.getName(),
                e.getCategoryId(),
                e.getBrand(),
                e.getSizeLabel(),
                e.getMrpPaise(),
                e.getIsFood(),
                e.getShelfLifeDays(),
                e.getImageUrl(),
                e.getDescription(),
                e.getIsActive(),
                e.getCreatedBy(),
                e.getCreatedAt());
    }

    public static SampleProduct toEntity(SampleProductDTO d) {
        SampleProduct e = new SampleProduct();
        e.setId(d.id());
        e.setSku(d.sku());
        e.setName(d.name());
        e.setCategoryId(d.categoryId());
        e.setBrand(d.brand());
        e.setSizeLabel(d.sizeLabel());
        e.setMrpPaise(d.mrpPaise());
        e.setIsFood(d.isFood());
        e.setShelfLifeDays(d.shelfLifeDays());
        e.setImageUrl(d.imageUrl());
        e.setDescription(d.description());
        e.setIsActive(d.isActive());
        e.setCreatedBy(d.createdBy());
        e.setCreatedAt(d.createdAt());
        return e;
    }
}
