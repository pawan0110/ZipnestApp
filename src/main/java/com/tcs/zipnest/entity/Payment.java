package com.tcs.zipnest.entity;

import com.tcs.zipnest.enums.PaymentMethod;
import com.tcs.zipnest.enums.PaymentStatus;
import java.time.OffsetDateTime;

/** Entity for table "payment". */
public class Payment {
    private Long id;
    private Long orderId;
    private PaymentMethod method;
    private PaymentStatus status;
    private Long amountPaise;
    private String gatewayRef;
    private String failureReason;
    private OffsetDateTime createdAt;
    private OffsetDateTime updatedAt;

    public Payment() {}

    public Long getId() { return id; }
    public void setId(Long value) { this.id = value; }
    public Long getOrderId() { return orderId; }
    public void setOrderId(Long value) { this.orderId = value; }
    public PaymentMethod getMethod() { return method; }
    public void setMethod(PaymentMethod value) { this.method = value; }
    public PaymentStatus getStatus() { return status; }
    public void setStatus(PaymentStatus value) { this.status = value; }
    public Long getAmountPaise() { return amountPaise; }
    public void setAmountPaise(Long value) { this.amountPaise = value; }
    public String getGatewayRef() { return gatewayRef; }
    public void setGatewayRef(String value) { this.gatewayRef = value; }
    public String getFailureReason() { return failureReason; }
    public void setFailureReason(String value) { this.failureReason = value; }
    public OffsetDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(OffsetDateTime value) { this.createdAt = value; }
    public OffsetDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(OffsetDateTime value) { this.updatedAt = value; }

    @Override
    public String toString() {
        return "Payment{id=" + id + "}";
    }
}
