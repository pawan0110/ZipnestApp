package com.tcs.zipnest.entity;

import java.time.OffsetDateTime;

/** Entity for table "app_setting". */
public class AppSetting {
    private String settingKey;
    private String settingValue;
    private String description;
    private OffsetDateTime updatedAt;

    public AppSetting() {}

    public String getSettingKey() { return settingKey; }
    public void setSettingKey(String value) { this.settingKey = value; }
    public String getSettingValue() { return settingValue; }
    public void setSettingValue(String value) { this.settingValue = value; }
    public String getDescription() { return description; }
    public void setDescription(String value) { this.description = value; }
    public OffsetDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(OffsetDateTime value) { this.updatedAt = value; }

    @Override
    public String toString() {
        return "AppSetting{settingKey=" + settingKey + "}";
    }
}
