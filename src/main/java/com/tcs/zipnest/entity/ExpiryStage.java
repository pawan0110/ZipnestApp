package com.tcs.zipnest.entity;

import com.tcs.zipnest.enums.ExpiryStageCode;
import java.math.BigDecimal;

/** Entity for table "expiry_stage". */
public class ExpiryStage {
    private ExpiryStageCode code;
    private BigDecimal minUsedPct;
    private Integer discountPct;
    private Short sortOrder;

    public ExpiryStage() {}

    public ExpiryStageCode getCode() { return code; }
    public void setCode(ExpiryStageCode value) { this.code = value; }
    public BigDecimal getMinUsedPct() { return minUsedPct; }
    public void setMinUsedPct(BigDecimal value) { this.minUsedPct = value; }
    public Integer getDiscountPct() { return discountPct; }
    public void setDiscountPct(Integer value) { this.discountPct = value; }
    public Short getSortOrder() { return sortOrder; }
    public void setSortOrder(Short value) { this.sortOrder = value; }

    @Override
    public String toString() {
        return "ExpiryStage{code=" + code + "}";
    }
}
