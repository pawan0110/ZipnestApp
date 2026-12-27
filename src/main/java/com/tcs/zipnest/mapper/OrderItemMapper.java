package com.tcs.zipnest.mapper;

import com.tcs.zipnest.dto.OrderItemDTO;
import com.tcs.zipnest.entity.OrderItem;

public class OrderItemMapper {

    public static OrderItemDTO toDto(OrderItem e) {
        return new OrderItemDTO(
                e.getId(),
                e.getOrderId(),
                e.getProductId(),
                e.getBatchId(),
                e.getProductName(),
                e.getQuantity(),
                e.getMrpPaise(),
                e.getDiscountPct(),
                e.getUnitPricePaise(),
                e.getLineTotalPaise());
    }

    public static OrderItem toEntity(OrderItemDTO d) {
        OrderItem e = new OrderItem();
        e.setId(d.id());
        e.setOrderId(d.orderId());
        e.setProductId(d.productId());
        e.setBatchId(d.batchId());
        e.setProductName(d.productName());
        e.setQuantity(d.quantity());
        e.setMrpPaise(d.mrpPaise());
        e.setDiscountPct(d.discountPct());
        e.setUnitPricePaise(d.unitPricePaise());
        e.setLineTotalPaise(d.lineTotalPaise());
        return e;
    }
}
