package com.tcs.zipnest.entity;

import com.tcs.zipnest.enums.AddressLabel;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

/** Entity for table "address". */
public class Address {
    private Long id;
    private Long customerId;
    private AddressLabel label;
    private String fullName;
    private String mobile;
    private String houseNo;
    private String street;
    private String landmark;
    private BigDecimal latitude;
    private BigDecimal longitude;
    private Boolean isDefault;
    private Boolean isDeleted;
    private OffsetDateTime createdAt;

    public Address() {}

    public Long getId() { return id; }
    public void setId(Long value) { this.id = value; }
    public Long getCustomerId() { return customerId; }
    public void setCustomerId(Long value) { this.customerId = value; }
    public AddressLabel getLabel() { return label; }
    public void setLabel(AddressLabel value) { this.label = value; }
    public String getFullName() { return fullName; }
    public void setFullName(String value) { this.fullName = value; }
    public String getMobile() { return mobile; }
    public void setMobile(String value) { this.mobile = value; }
    public String getHouseNo() { return houseNo; }
    public void setHouseNo(String value) { this.houseNo = value; }
    public String getStreet() { return street; }
    public void setStreet(String value) { this.street = value; }
    public String getLandmark() { return landmark; }
    public void setLandmark(String value) { this.landmark = value; }
    public BigDecimal getLatitude() { return latitude; }
    public void setLatitude(BigDecimal value) { this.latitude = value; }
    public BigDecimal getLongitude() { return longitude; }
    public void setLongitude(BigDecimal value) { this.longitude = value; }
    public Boolean getIsDefault() { return isDefault; }
    public void setIsDefault(Boolean value) { this.isDefault = value; }
    public Boolean getIsDeleted() { return isDeleted; }
    public void setIsDeleted(Boolean value) { this.isDeleted = value; }
    public OffsetDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(OffsetDateTime value) { this.createdAt = value; }

    @Override
    public String toString() {
        return "Address{id=" + id + "}";
    }
}
