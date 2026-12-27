package com.tcs.zipnest.mapper;

import com.tcs.zipnest.dto.AppSettingDTO;
import com.tcs.zipnest.entity.AppSetting;

public class AppSettingMapper {

    public static AppSettingDTO toDto(AppSetting e) {
        return new AppSettingDTO(
                e.getSettingKey(),
                e.getSettingValue(),
                e.getDescription(),
                e.getUpdatedAt());
    }

    public static AppSetting toEntity(AppSettingDTO d) {
        AppSetting e = new AppSetting();
        e.setSettingKey(d.settingKey());
        e.setSettingValue(d.settingValue());
        e.setDescription(d.description());
        e.setUpdatedAt(d.updatedAt());
        return e;
    }
}
