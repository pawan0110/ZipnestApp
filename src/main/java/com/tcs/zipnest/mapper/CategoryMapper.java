package com.tcs.zipnest.mapper;

import com.tcs.zipnest.dto.CategoryDTO;
import com.tcs.zipnest.entity.Category;

public class CategoryMapper {

    public static CategoryDTO toDto(Category e) {
        return new CategoryDTO(
                e.getId(),
                e.getName(),
                e.getSortOrder(),
                e.getIsActive());
    }

    public static Category toEntity(CategoryDTO d) {
        Category e = new Category();
        e.setId(d.id());
        e.setName(d.name());
        e.setSortOrder(d.sortOrder());
        e.setIsActive(d.isActive());
        return e;
    }
}
