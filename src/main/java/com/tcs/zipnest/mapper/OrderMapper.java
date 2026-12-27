package com.tcs.zipnest.mapper;

import com.tcs.zipnest.dto.OrderDTO;
import com.tcs.zipnest.entity.Order;

public class OrderMapper {

    public static OrderDTO toDto(Order e) {
        return new OrderDTO(
                e.getId(),
                e.getOrderNo(),
                e.getIdempotencyKey(),
                e.getCustomerId(),
                e.getDarkStoreId(),
                e.getAddressId(),
                e.getDeliveryAddress(),
                e.getDistanceKm(),
                e.getEtaMinutes(),
                e.getStatus(),
                e.getMrpTotalPaise(),
                e.getOfferDiscountPaise(),
                e.getDeliveryFeePaise(),
                e.getPayablePaise(),
                e.getPlacedAt(),
                e.getDeliveredAt(),
                e.getCancelledAt(),
                e.getCancelReason());
    }

    public static Order toEntity(OrderDTO d) {
        Order e = new Order();
        e.setId(d.id());
        e.setOrderNo(d.orderNo());
        e.setIdempotencyKey(d.idempotencyKey());
        e.setCustomerId(d.customerId());
        e.setDarkStoreId(d.darkStoreId());
        e.setAddressId(d.addressId());
        e.setDeliveryAddress(d.deliveryAddress());
        e.setDistanceKm(d.distanceKm());
        e.setEtaMinutes(d.etaMinutes());
        e.setStatus(d.status());
        e.setMrpTotalPaise(d.mrpTotalPaise());
        e.setOfferDiscountPaise(d.offerDiscountPaise());
        e.setDeliveryFeePaise(d.deliveryFeePaise());
        e.setPayablePaise(d.payablePaise());
        e.setPlacedAt(d.placedAt());
        e.setDeliveredAt(d.deliveredAt());
        e.setCancelledAt(d.cancelledAt());
        e.setCancelReason(d.cancelReason());
        return e;
    }
}
