package com.tcs.zipnest.entity;

import java.time.OffsetDateTime;

/** Entity for table "cart". */
public class Cart {
    private Long id;
    private Long customerId;
    private Long darkStoreId;
    private OffsetDateTime updatedAt;

    public Cart() {}

    public Long getId() { return id; }
    public void setId(Long value) { this.id = value; }
    public Long getCustomerId() { return customerId; }
    public void setCustomerId(Long value) { this.customerId = value; }
    public Long getDarkStoreId() { return darkStoreId; }
    public void setDarkStoreId(Long value) { this.darkStoreId = value; }
    public OffsetDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(OffsetDateTime value) { this.updatedAt = value; }

    @Override
    public String toString() {
        return "Cart{id=" + id + "}";
    }
}
