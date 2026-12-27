package com.tcs.zipnest.mapper;

import com.tcs.zipnest.dto.OfferDTO;
import com.tcs.zipnest.entity.Offer;

public class OfferMapper {

    public static OfferDTO toDto(Offer e) {
        return new OfferDTO(
                e.getId(),
                e.getBatchId(),
                e.getStageCode(),
                e.getDiscountPct(),
                e.getStatus(),
                e.getRequestedBy(),
                e.getRequestedAt(),
                e.getDecidedBy(),
                e.getDecidedAt(),
                e.getRejectReason(),
                e.getValidUntil());
    }

    public static Offer toEntity(OfferDTO d) {
        Offer e = new Offer();
        e.setId(d.id());
        e.setBatchId(d.batchId());
        e.setStageCode(d.stageCode());
        e.setDiscountPct(d.discountPct());
        e.setStatus(d.status());
        e.setRequestedBy(d.requestedBy());
        e.setRequestedAt(d.requestedAt());
        e.setDecidedBy(d.decidedBy());
        e.setDecidedAt(d.decidedAt());
        e.setRejectReason(d.rejectReason());
        e.setValidUntil(d.validUntil());
        return e;
    }
}
