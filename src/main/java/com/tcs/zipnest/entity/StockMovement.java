package com.tcs.zipnest.entity;

import com.tcs.zipnest.enums.StockMovementType;
import java.time.OffsetDateTime;

/** Entity for table "stock_movement". */
public class StockMovement {
    private Long id;
    private Long batchId;
    private StockMovementType type;
    private Integer quantity;
    private Long orderItemId;
    private Long shelfPullId;
    private Long createdBy;
    private String note;
    private OffsetDateTime createdAt;

    public StockMovement() {}

    public Long getId() { return id; }
    public void setId(Long value) { this.id = value; }
    public Long getBatchId() { return batchId; }
    public void setBatchId(Long value) { this.batchId = value; }
    public StockMovementType getType() { return type; }
    public void setType(StockMovementType value) { this.type = value; }
    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer value) { this.quantity = value; }
    public Long getOrderItemId() { return orderItemId; }
    public void setOrderItemId(Long value) { this.orderItemId = value; }
    public Long getShelfPullId() { return shelfPullId; }
    public void setShelfPullId(Long value) { this.shelfPullId = value; }
    public Long getCreatedBy() { return createdBy; }
    public void setCreatedBy(Long value) { this.createdBy = value; }
    public String getNote() { return note; }
    public void setNote(String value) { this.note = value; }
    public OffsetDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(OffsetDateTime value) { this.createdAt = value; }

    @Override
    public String toString() {
        return "StockMovement{id=" + id + "}";
    }
}
