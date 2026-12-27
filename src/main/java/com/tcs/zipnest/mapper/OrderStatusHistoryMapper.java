package com.tcs.zipnest.mapper;

import com.tcs.zipnest.dto.OrderStatusHistoryDTO;
import com.tcs.zipnest.entity.OrderStatusHistory;

public class OrderStatusHistoryMapper {

    public static OrderStatusHistoryDTO toDto(OrderStatusHistory e) {
        return new OrderStatusHistoryDTO(
                e.getId(),
                e.getOrderId(),
                e.getStatus(),
                e.getChangedBy(),
                e.getNote(),
                e.getChangedAt());
    }

    public static OrderStatusHistory toEntity(OrderStatusHistoryDTO d) {
        OrderStatusHistory e = new OrderStatusHistory();
        e.setId(d.id());
        e.setOrderId(d.orderId());
        e.setStatus(d.status());
        e.setChangedBy(d.changedBy());
        e.setNote(d.note());
        e.setChangedAt(d.changedAt());
        return e;
    }
}
