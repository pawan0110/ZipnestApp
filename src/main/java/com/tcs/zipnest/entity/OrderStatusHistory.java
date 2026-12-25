package com.tcs.zipnest.entity;

import java.time.OffsetDateTime;

/** Entity for table "order_status_history". */
public class OrderStatusHistory {
    private Long id;
    private Long orderId;
    private String status;
    private Long changedBy;
    private String note;
    private OffsetDateTime changedAt;

    public OrderStatusHistory() {}

    public Long getId() { return id; }
    public void setId(Long value) { this.id = value; }
    public Long getOrderId() { return orderId; }
    public void setOrderId(Long value) { this.orderId = value; }
    public String getStatus() { return status; }
    public void setStatus(String value) { this.status = value; }
    public Long getChangedBy() { return changedBy; }
    public void setChangedBy(Long value) { this.changedBy = value; }
    public String getNote() { return note; }
    public void setNote(String value) { this.note = value; }
    public OffsetDateTime getChangedAt() { return changedAt; }
    public void setChangedAt(OffsetDateTime value) { this.changedAt = value; }

    @Override
    public String toString() {
        return "OrderStatusHistory{id=" + id + "}";
    }
}
