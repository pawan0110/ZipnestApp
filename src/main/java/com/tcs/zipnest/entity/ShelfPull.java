package com.tcs.zipnest.entity;

import com.tcs.zipnest.enums.ShelfPullAction;
import com.tcs.zipnest.enums.ShelfPullReason;
import com.tcs.zipnest.enums.ShelfPullStatus;
import java.time.OffsetDateTime;

/** Entity for table "shelf_pull". */
public class ShelfPull {
    private Long id;
    private Long batchId;
    private Integer quantity;
    private ShelfPullReason reason;
    private ShelfPullAction action;
    private ShelfPullStatus status;
    private Long requestedBy;
    private OffsetDateTime requestedAt;
    private Long decidedBy;
    private OffsetDateTime decidedAt;
    private String rejectReason;
    private OffsetDateTime completedAt;
    private String referenceNo;
    private String notes;

    public ShelfPull() {}

    public Long getId() { return id; }
    public void setId(Long value) { this.id = value; }
    public Long getBatchId() { return batchId; }
    public void setBatchId(Long value) { this.batchId = value; }
    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer value) { this.quantity = value; }
    public ShelfPullReason getReason() { return reason; }
    public void setReason(ShelfPullReason value) { this.reason = value; }
    public ShelfPullAction getAction() { return action; }
    public void setAction(ShelfPullAction value) { this.action = value; }
    public ShelfPullStatus getStatus() { return status; }
    public void setStatus(ShelfPullStatus value) { this.status = value; }
    public Long getRequestedBy() { return requestedBy; }
    public void setRequestedBy(Long value) { this.requestedBy = value; }
    public OffsetDateTime getRequestedAt() { return requestedAt; }
    public void setRequestedAt(OffsetDateTime value) { this.requestedAt = value; }
    public Long getDecidedBy() { return decidedBy; }
    public void setDecidedBy(Long value) { this.decidedBy = value; }
    public OffsetDateTime getDecidedAt() { return decidedAt; }
    public void setDecidedAt(OffsetDateTime value) { this.decidedAt = value; }
    public String getRejectReason() { return rejectReason; }
    public void setRejectReason(String value) { this.rejectReason = value; }
    public OffsetDateTime getCompletedAt() { return completedAt; }
    public void setCompletedAt(OffsetDateTime value) { this.completedAt = value; }
    public String getReferenceNo() { return referenceNo; }
    public void setReferenceNo(String value) { this.referenceNo = value; }
    public String getNotes() { return notes; }
    public void setNotes(String value) { this.notes = value; }

    @Override
    public String toString() {
        return "ShelfPull{id=" + id + "}";
    }
}
