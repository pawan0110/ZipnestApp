package com.tcs.zipnest.mapper;

import com.tcs.zipnest.dto.ExpiryStageDTO;
import com.tcs.zipnest.entity.ExpiryStage;

public class ExpiryStageMapper {

    public static ExpiryStageDTO toDto(ExpiryStage e) {
        return new ExpiryStageDTO(
                e.getCode(),
                e.getMinUsedPct(),
                e.getDiscountPct(),
                e.getSortOrder());
    }

    public static ExpiryStage toEntity(ExpiryStageDTO d) {
        ExpiryStage e = new ExpiryStage();
        e.setCode(d.code());
        e.setMinUsedPct(d.minUsedPct());
        e.setDiscountPct(d.discountPct());
        e.setSortOrder(d.sortOrder());
        return e;
    }
}
