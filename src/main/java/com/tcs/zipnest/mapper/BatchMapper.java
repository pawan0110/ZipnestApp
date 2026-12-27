package com.tcs.zipnest.mapper;

import com.tcs.zipnest.dto.BatchDTO;
import com.tcs.zipnest.entity.Batch;

public class BatchMapper {

    public static BatchDTO toDto(Batch e) {
        return new BatchDTO(
                e.getId(),
                e.getProductId(),
                e.getBatchNo(),
                e.getSupplierName(),
                e.getPurchaseDate(),
                e.getMfgDate(),
                e.getExpiryDate(),
                e.getReceivedQty(),
                e.getAvailableQty(),
                e.getReservedQty(),
                e.getSoldQty(),
                e.getDisposedQty(),
                e.getCondition(),
                e.getReceivedBy(),
                e.getCreatedAt());
    }

    public static Batch toEntity(BatchDTO d) {
        Batch e = new Batch();
        e.setId(d.id());
        e.setProductId(d.productId());
        e.setBatchNo(d.batchNo());
        e.setSupplierName(d.supplierName());
        e.setPurchaseDate(d.purchaseDate());
        e.setMfgDate(d.mfgDate());
        e.setExpiryDate(d.expiryDate());
        e.setReceivedQty(d.receivedQty());
        e.setAvailableQty(d.availableQty());
        e.setReservedQty(d.reservedQty());
        e.setSoldQty(d.soldQty());
        e.setDisposedQty(d.disposedQty());
        e.setCondition(d.condition());
        e.setReceivedBy(d.receivedBy());
        e.setCreatedAt(d.createdAt());
        return e;
    }
}
