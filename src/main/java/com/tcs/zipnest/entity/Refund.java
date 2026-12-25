package com.tcs.zipnest.entity;

import com.tcs.zipnest.enums.RefundStatus;
import java.time.OffsetDateTime;

/** Entity for table "refund". */
public class Refund {
    private Long id;
    private Long paymentId;
    private Long amountPaise;
    private String reason;
    private RefundStatus status;
    private OffsetDateTime createdAt;
    private OffsetDateTime completedAt;

    public Refund() {}

    public Long getId() { return id; }
    public void setId(Long value) { this.id = value; }
    public Long getPaymentId() { return paymentId; }
    public void setPaymentId(Long value) { this.paymentId = value; }
    public Long getAmountPaise() { return amountPaise; }
    public void setAmountPaise(Long value) { this.amountPaise = value; }
    public String getReason() { return reason; }
    public void setReason(String value) { this.reason = value; }
    public RefundStatus getStatus() { return status; }
    public void setStatus(RefundStatus value) { this.status = value; }
    public OffsetDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(OffsetDateTime value) { this.createdAt = value; }
    public OffsetDateTime getCompletedAt() { return completedAt; }
    public void setCompletedAt(OffsetDateTime value) { this.completedAt = value; }

    @Override
    public String toString() {
        return "Refund{id=" + id + "}";
    }
}
