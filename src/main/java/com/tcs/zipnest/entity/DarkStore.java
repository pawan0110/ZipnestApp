package com.tcs.zipnest.entity;

import com.tcs.zipnest.enums.DarkStoreStatus;
import java.math.BigDecimal;
import java.time.LocalTime;
import java.time.OffsetDateTime;

/** Entity for table "dark_store". */
public class DarkStore {
    private Long id;
    private String code;
    private String name;
    private Long adminId;
    private String addressLine;
    private String city;
    private BigDecimal latitude;
    private BigDecimal longitude;
    private BigDecimal serviceRadiusKm;
    private String contactPhone;
    private LocalTime opensAt;
    private LocalTime closesAt;
    private DarkStoreStatus status;
    private OffsetDateTime createdAt;

    public DarkStore() {}

    public Long getId() { return id; }
    public void setId(Long value) { this.id = value; }
    public String getCode() { return code; }
    public void setCode(String value) { this.code = value; }
    public String getName() { return name; }
    public void setName(String value) { this.name = value; }
    public Long getAdminId() { return adminId; }
    public void setAdminId(Long value) { this.adminId = value; }
    public String getAddressLine() { return addressLine; }
    public void setAddressLine(String value) { this.addressLine = value; }
    public String getCity() { return city; }
    public void setCity(String value) { this.city = value; }
    public BigDecimal getLatitude() { return latitude; }
    public void setLatitude(BigDecimal value) { this.latitude = value; }
    public BigDecimal getLongitude() { return longitude; }
    public void setLongitude(BigDecimal value) { this.longitude = value; }
    public BigDecimal getServiceRadiusKm() { return serviceRadiusKm; }
    public void setServiceRadiusKm(BigDecimal value) { this.serviceRadiusKm = value; }
    public String getContactPhone() { return contactPhone; }
    public void setContactPhone(String value) { this.contactPhone = value; }
    public LocalTime getOpensAt() { return opensAt; }
    public void setOpensAt(LocalTime value) { this.opensAt = value; }
    public LocalTime getClosesAt() { return closesAt; }
    public void setClosesAt(LocalTime value) { this.closesAt = value; }
    public DarkStoreStatus getStatus() { return status; }
    public void setStatus(DarkStoreStatus value) { this.status = value; }
    public OffsetDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(OffsetDateTime value) { this.createdAt = value; }

    @Override
    public String toString() {
        return "DarkStore{id=" + id + "}";
    }
}
