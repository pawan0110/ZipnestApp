package com.tcs.zipnest.entity;

import com.tcs.zipnest.enums.BatchCondition;
import java.time.LocalDate;
import java.time.OffsetDateTime;

/** Entity for table "batch". */
public class Batch {
    private Long id;
    private Long productId;
    private String batchNo;
    private String supplierName;
    private LocalDate purchaseDate;
    private LocalDate mfgDate;
    private LocalDate expiryDate;
    private Integer receivedQty;
    private Integer availableQty;
    private Integer reservedQty;
    private Integer soldQty;
    private Integer disposedQty;
    private BatchCondition condition;
    private Long receivedBy;
    private OffsetDateTime createdAt;

    public Batch() {}

    public Long getId() { return id; }
    public void setId(Long value) { this.id = value; }
    public Long getProductId() { return productId; }
    public void setProductId(Long value) { this.productId = value; }
    public String getBatchNo() { return batchNo; }
    public void setBatchNo(String value) { this.batchNo = value; }
    public String getSupplierName() { return supplierName; }
    public void setSupplierName(String value) { this.supplierName = value; }
    public LocalDate getPurchaseDate() { return purchaseDate; }
    public void setPurchaseDate(LocalDate value) { this.purchaseDate = value; }
    public LocalDate getMfgDate() { return mfgDate; }
    public void setMfgDate(LocalDate value) { this.mfgDate = value; }
    public LocalDate getExpiryDate() { return expiryDate; }
    public void setExpiryDate(LocalDate value) { this.expiryDate = value; }
    public Integer getReceivedQty() { return receivedQty; }
    public void setReceivedQty(Integer value) { this.receivedQty = value; }
    public Integer getAvailableQty() { return availableQty; }
    public void setAvailableQty(Integer value) { this.availableQty = value; }
    public Integer getReservedQty() { return reservedQty; }
    public void setReservedQty(Integer value) { this.reservedQty = value; }
    public Integer getSoldQty() { return soldQty; }
    public void setSoldQty(Integer value) { this.soldQty = value; }
    public Integer getDisposedQty() { return disposedQty; }
    public void setDisposedQty(Integer value) { this.disposedQty = value; }
    public BatchCondition getCondition() { return condition; }
    public void setCondition(BatchCondition value) { this.condition = value; }
    public Long getReceivedBy() { return receivedBy; }
    public void setReceivedBy(Long value) { this.receivedBy = value; }
    public OffsetDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(OffsetDateTime value) { this.createdAt = value; }

    @Override
    public String toString() {
        return "Batch{id=" + id + "}";
    }
}
