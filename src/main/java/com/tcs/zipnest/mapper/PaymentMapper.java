package com.tcs.zipnest.mapper;

import com.tcs.zipnest.dto.PaymentDTO;
import com.tcs.zipnest.entity.Payment;

public class PaymentMapper {

    public static PaymentDTO toDto(Payment e) {
        return new PaymentDTO(
                e.getId(),
                e.getOrderId(),
                e.getMethod(),
                e.getStatus(),
                e.getAmountPaise(),
                e.getGatewayRef(),
                e.getFailureReason(),
                e.getCreatedAt(),
                e.getUpdatedAt());
    }

    public static Payment toEntity(PaymentDTO d) {
        Payment e = new Payment();
        e.setId(d.id());
        e.setOrderId(d.orderId());
        e.setMethod(d.method());
        e.setStatus(d.status());
        e.setAmountPaise(d.amountPaise());
        e.setGatewayRef(d.gatewayRef());
        e.setFailureReason(d.failureReason());
        e.setCreatedAt(d.createdAt());
        e.setUpdatedAt(d.updatedAt());
        return e;
    }
}
