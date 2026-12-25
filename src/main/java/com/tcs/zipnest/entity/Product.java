package com.tcs.zipnest.entity;

import com.tcs.zipnest.enums.ProductStatus;
import java.time.OffsetDateTime;

/** Entity for table "product". */
public class Product {
    private Long id;
    private Long darkStoreId;
    private Long sampleProductId;
    private Long mrpPaise;
    private Integer reorderLevel;
    private ProductStatus status;
    private Long listedBy;
    private OffsetDateTime createdAt;

    public Product() {}

    public Long getId() { return id; }
    public void setId(Long value) { this.id = value; }
    public Long getDarkStoreId() { return darkStoreId; }
    public void setDarkStoreId(Long value) { this.darkStoreId = value; }
    public Long getSampleProductId() { return sampleProductId; }
    public void setSampleProductId(Long value) { this.sampleProductId = value; }
    public Long getMrpPaise() { return mrpPaise; }
    public void setMrpPaise(Long value) { this.mrpPaise = value; }
    public Integer getReorderLevel() { return reorderLevel; }
    public void setReorderLevel(Integer value) { this.reorderLevel = value; }
    public ProductStatus getStatus() { return status; }
    public void setStatus(ProductStatus value) { this.status = value; }
    public Long getListedBy() { return listedBy; }
    public void setListedBy(Long value) { this.listedBy = value; }
    public OffsetDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(OffsetDateTime value) { this.createdAt = value; }

    @Override
    public String toString() {
        return "Product{id=" + id + "}";
    }
}
