package com.tcs.zipnest.entity;

import java.time.OffsetDateTime;

/** Entity for table "sample_product". */
public class SampleProduct {
    private Long id;
    private String sku;
    private String name;
    private Long categoryId;
    private String brand;
    private String sizeLabel;
    private Long mrpPaise;
    private Boolean isFood;
    private Integer shelfLifeDays;
    private String imageUrl;
    private String description;
    private Boolean isActive;
    private Long createdBy;
    private OffsetDateTime createdAt;

    public SampleProduct() {}

    public Long getId() { return id; }
    public void setId(Long value) { this.id = value; }
    public String getSku() { return sku; }
    public void setSku(String value) { this.sku = value; }
    public String getName() { return name; }
    public void setName(String value) { this.name = value; }
    public Long getCategoryId() { return categoryId; }
    public void setCategoryId(Long value) { this.categoryId = value; }
    public String getBrand() { return brand; }
    public void setBrand(String value) { this.brand = value; }
    public String getSizeLabel() { return sizeLabel; }
    public void setSizeLabel(String value) { this.sizeLabel = value; }
    public Long getMrpPaise() { return mrpPaise; }
    public void setMrpPaise(Long value) { this.mrpPaise = value; }
    public Boolean getIsFood() { return isFood; }
    public void setIsFood(Boolean value) { this.isFood = value; }
    public Integer getShelfLifeDays() { return shelfLifeDays; }
    public void setShelfLifeDays(Integer value) { this.shelfLifeDays = value; }
    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String value) { this.imageUrl = value; }
    public String getDescription() { return description; }
    public void setDescription(String value) { this.description = value; }
    public Boolean getIsActive() { return isActive; }
    public void setIsActive(Boolean value) { this.isActive = value; }
    public Long getCreatedBy() { return createdBy; }
    public void setCreatedBy(Long value) { this.createdBy = value; }
    public OffsetDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(OffsetDateTime value) { this.createdAt = value; }

    @Override
    public String toString() {
        return "SampleProduct{id=" + id + "}";
    }
}
