package com.tcs.zipnest.entity;

import com.tcs.zipnest.enums.ExpiryStageCode;
import com.tcs.zipnest.enums.OfferStatus;
import java.time.LocalDate;
import java.time.OffsetDateTime;

/** Entity for table "offer". */
public class Offer {
    private Long id;
    private Long batchId;
    private ExpiryStageCode stageCode;
    private Integer discountPct;
    private OfferStatus status;
    private Long requestedBy;
    private OffsetDateTime requestedAt;
    private Long decidedBy;
    private OffsetDateTime decidedAt;
    private String rejectReason;
    private LocalDate validUntil;

    public Offer() {}

    public Long getId() { return id; }
    public void setId(Long value) { this.id = value; }
    public Long getBatchId() { return batchId; }
    public void setBatchId(Long value) { this.batchId = value; }
    public ExpiryStageCode getStageCode() { return stageCode; }
    public void setStageCode(ExpiryStageCode value) { this.stageCode = value; }
    public Integer getDiscountPct() { return discountPct; }
    public void setDiscountPct(Integer value) { this.discountPct = value; }
    public OfferStatus getStatus() { return status; }
    public void setStatus(OfferStatus value) { this.status = value; }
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
    public LocalDate getValidUntil() { return validUntil; }
    public void setValidUntil(LocalDate value) { this.validUntil = value; }

    @Override
    public String toString() {
        return "Offer{id=" + id + "}";
    }
}
