package com.tcs.zipnest.entity;

import com.tcs.zipnest.enums.OrderStatus;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

/** Entity for table "orders". */
public class Order {
    private Long id;
    private String orderNo;
    private String idempotencyKey;
    private Long customerId;
    private Long darkStoreId;
    private Long addressId;
    private String deliveryAddress;
    private BigDecimal distanceKm;
    private Short etaMinutes;
    private OrderStatus status;
    private Long mrpTotalPaise;
    private Long offerDiscountPaise;
    private Long deliveryFeePaise;
    private Long payablePaise;
    private OffsetDateTime placedAt;
    private OffsetDateTime deliveredAt;
    private OffsetDateTime cancelledAt;
    private String cancelReason;

    public Order() {}

    public Long getId() { return id; }
    public void setId(Long value) { this.id = value; }
    public String getOrderNo() { return orderNo; }
    public void setOrderNo(String value) { this.orderNo = value; }
    public String getIdempotencyKey() { return idempotencyKey; }
    public void setIdempotencyKey(String value) { this.idempotencyKey = value; }
    public Long getCustomerId() { return customerId; }
    public void setCustomerId(Long value) { this.customerId = value; }
    public Long getDarkStoreId() { return darkStoreId; }
    public void setDarkStoreId(Long value) { this.darkStoreId = value; }
    public Long getAddressId() { return addressId; }
    public void setAddressId(Long value) { this.addressId = value; }
    public String getDeliveryAddress() { return deliveryAddress; }
    public void setDeliveryAddress(String value) { this.deliveryAddress = value; }
    public BigDecimal getDistanceKm() { return distanceKm; }
    public void setDistanceKm(BigDecimal value) { this.distanceKm = value; }
    public Short getEtaMinutes() { return etaMinutes; }
    public void setEtaMinutes(Short value) { this.etaMinutes = value; }
    public OrderStatus getStatus() { return status; }
    public void setStatus(OrderStatus value) { this.status = value; }
    public Long getMrpTotalPaise() { return mrpTotalPaise; }
    public void setMrpTotalPaise(Long value) { this.mrpTotalPaise = value; }
    public Long getOfferDiscountPaise() { return offerDiscountPaise; }
    public void setOfferDiscountPaise(Long value) { this.offerDiscountPaise = value; }
    public Long getDeliveryFeePaise() { return deliveryFeePaise; }
    public void setDeliveryFeePaise(Long value) { this.deliveryFeePaise = value; }
    public Long getPayablePaise() { return payablePaise; }
    public void setPayablePaise(Long value) { this.payablePaise = value; }
    public OffsetDateTime getPlacedAt() { return placedAt; }
    public void setPlacedAt(OffsetDateTime value) { this.placedAt = value; }
    public OffsetDateTime getDeliveredAt() { return deliveredAt; }
    public void setDeliveredAt(OffsetDateTime value) { this.deliveredAt = value; }
    public OffsetDateTime getCancelledAt() { return cancelledAt; }
    public void setCancelledAt(OffsetDateTime value) { this.cancelledAt = value; }
    public String getCancelReason() { return cancelReason; }
    public void setCancelReason(String value) { this.cancelReason = value; }

    @Override
    public String toString() {
        return "Order{id=" + id + "}";
    }
}
