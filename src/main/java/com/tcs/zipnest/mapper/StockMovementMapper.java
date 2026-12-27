package com.tcs.zipnest.mapper;

import com.tcs.zipnest.dto.StockMovementDTO;
import com.tcs.zipnest.entity.StockMovement;

public class StockMovementMapper {

    public static StockMovementDTO toDto(StockMovement e) {
        return new StockMovementDTO(
                e.getId(),
                e.getBatchId(),
                e.getType(),
                e.getQuantity(),
                e.getOrderItemId(),
                e.getShelfPullId(),
                e.getCreatedBy(),
                e.getNote(),
                e.getCreatedAt());
    }

    public static StockMovement toEntity(StockMovementDTO d) {
        StockMovement e = new StockMovement();
        e.setId(d.id());
        e.setBatchId(d.batchId());
        e.setType(d.type());
        e.setQuantity(d.quantity());
        e.setOrderItemId(d.orderItemId());
        e.setShelfPullId(d.shelfPullId());
        e.setCreatedBy(d.createdBy());
        e.setNote(d.note());
        e.setCreatedAt(d.createdAt());
        return e;
    }
}
