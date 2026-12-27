package com.tcs.zipnest.mapper;

import com.tcs.zipnest.dto.RefundDTO;
import com.tcs.zipnest.entity.Refund;

public class RefundMapper {

    public static RefundDTO toDto(Refund e) {
        return new RefundDTO(
                e.getId(),
                e.getPaymentId(),
                e.getAmountPaise(),
                e.getReason(),
                e.getStatus(),
                e.getCreatedAt(),
                e.getCompletedAt());
    }

    public static Refund toEntity(RefundDTO d) {
        Refund e = new Refund();
        e.setId(d.id());
        e.setPaymentId(d.paymentId());
        e.setAmountPaise(d.amountPaise());
        e.setReason(d.reason());
        e.setStatus(d.status());
        e.setCreatedAt(d.createdAt());
        e.setCompletedAt(d.completedAt());
        return e;
    }
}
