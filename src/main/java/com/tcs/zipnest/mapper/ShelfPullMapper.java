package com.tcs.zipnest.mapper;

import com.tcs.zipnest.dto.ShelfPullDTO;
import com.tcs.zipnest.entity.ShelfPull;

public class ShelfPullMapper {

    public static ShelfPullDTO toDto(ShelfPull e) {
        return new ShelfPullDTO(
                e.getId(),
                e.getBatchId(),
                e.getQuantity(),
                e.getReason(),
                e.getAction(),
                e.getStatus(),
                e.getRequestedBy(),
                e.getRequestedAt(),
                e.getDecidedBy(),
                e.getDecidedAt(),
                e.getRejectReason(),
                e.getCompletedAt(),
                e.getReferenceNo(),
                e.getNotes());
    }

    public static ShelfPull toEntity(ShelfPullDTO d) {
        ShelfPull e = new ShelfPull();
        e.setId(d.id());
        e.setBatchId(d.batchId());
        e.setQuantity(d.quantity());
        e.setReason(d.reason());
        e.setAction(d.action());
        e.setStatus(d.status());
        e.setRequestedBy(d.requestedBy());
        e.setRequestedAt(d.requestedAt());
        e.setDecidedBy(d.decidedBy());
        e.setDecidedAt(d.decidedAt());
        e.setRejectReason(d.rejectReason());
        e.setCompletedAt(d.completedAt());
        e.setReferenceNo(d.referenceNo());
        e.setNotes(d.notes());
        return e;
    }
}
