package com.tcs.zipnest.entity;

import com.tcs.zipnest.enums.NotificationType;
import java.time.OffsetDateTime;

/** Entity for table "notification". */
public class Notification {
    private Long id;
    private Long userId;
    private NotificationType type;
    private String title;
    private String message;
    private String linkUrl;
    private String dedupeKey;
    private Boolean isRead;
    private OffsetDateTime createdAt;

    public Notification() {}

    public Long getId() { return id; }
    public void setId(Long value) { this.id = value; }
    public Long getUserId() { return userId; }
    public void setUserId(Long value) { this.userId = value; }
    public NotificationType getType() { return type; }
    public void setType(NotificationType value) { this.type = value; }
    public String getTitle() { return title; }
    public void setTitle(String value) { this.title = value; }
    public String getMessage() { return message; }
    public void setMessage(String value) { this.message = value; }
    public String getLinkUrl() { return linkUrl; }
    public void setLinkUrl(String value) { this.linkUrl = value; }
    public String getDedupeKey() { return dedupeKey; }
    public void setDedupeKey(String value) { this.dedupeKey = value; }
    public Boolean getIsRead() { return isRead; }
    public void setIsRead(Boolean value) { this.isRead = value; }
    public OffsetDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(OffsetDateTime value) { this.createdAt = value; }

    @Override
    public String toString() {
        return "Notification{id=" + id + "}";
    }
}
