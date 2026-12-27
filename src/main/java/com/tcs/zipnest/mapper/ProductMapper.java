package com.tcs.zipnest.mapper;

import com.tcs.zipnest.dto.ProductDTO;
import com.tcs.zipnest.entity.Product;

public class ProductMapper {

    public static ProductDTO toDto(Product e) {
        return new ProductDTO(
                e.getId(),
                e.getDarkStoreId(),
                e.getSampleProductId(),
                e.getMrpPaise(),
                e.getReorderLevel(),
                e.getStatus(),
                e.getListedBy(),
                e.getCreatedAt());
    }

    public static Product toEntity(ProductDTO d) {
        Product e = new Product();
        e.setId(d.id());
        e.setDarkStoreId(d.darkStoreId());
        e.setSampleProductId(d.sampleProductId());
        e.setMrpPaise(d.mrpPaise());
        e.setReorderLevel(d.reorderLevel());
        e.setStatus(d.status());
        e.setListedBy(d.listedBy());
        e.setCreatedAt(d.createdAt());
        return e;
    }
}
