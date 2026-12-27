package com.tcs.zipnest.mapper;

import com.tcs.zipnest.dto.NotificationDTO;
import com.tcs.zipnest.entity.Notification;

public class NotificationMapper {

    public static NotificationDTO toDto(Notification e) {
        return new NotificationDTO(
                e.getId(),
                e.getUserId(),
                e.getType(),
                e.getTitle(),
                e.getMessage(),
                e.getLinkUrl(),
                e.getDedupeKey(),
                e.getIsRead(),
                e.getCreatedAt());
    }

    public static Notification toEntity(NotificationDTO d) {
        Notification e = new Notification();
        e.setId(d.id());
        e.setUserId(d.userId());
        e.setType(d.type());
        e.setTitle(d.title());
        e.setMessage(d.message());
        e.setLinkUrl(d.linkUrl());
        e.setDedupeKey(d.dedupeKey());
        e.setIsRead(d.isRead());
        e.setCreatedAt(d.createdAt());
        return e;
    }
}
