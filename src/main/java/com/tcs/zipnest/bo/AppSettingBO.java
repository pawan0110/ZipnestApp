package com.tcs.zipnest.bo;

import java.util.List;
import com.tcs.zipnest.dao.AppSettingDao;
import com.tcs.zipnest.entity.AppSetting;
import com.tcs.zipnest.exception.BusinessException;

/** Business rules for "app_setting". Check the data here, then call the DAO. */
public class AppSettingBO {
    private final AppSettingDao dao;

    public AppSettingBO(AppSettingDao dao) {
        this.dao = dao;
    }

    public AppSetting add(AppSetting e) {
        validate(e);
        return dao.insert(e);
    }

    public AppSetting getById(String id) {
        return dao.findById(id)
                .orElseThrow(() -> new BusinessException("AppSetting not found: " + id));
    }

    public List<AppSetting> getAll() {
        return dao.findAll();
    }

    public void modify(AppSetting e) {
        validate(e);
        if (!dao.update(e)) {
            throw new BusinessException("AppSetting not found for update");
        }
    }

    public void remove(String id) {
        if (!dao.deleteById(id)) {
            throw new BusinessException("AppSetting not found: " + id);
        }
    }

    private void validate(AppSetting e) {
        if (e == null) {
            throw new BusinessException("AppSetting is missing");
        }
        if (e.getSettingKey() == null || e.getSettingKey().isBlank()) {
            throw new BusinessException("setting_key is required");
        }
        if (e.getSettingValue() == null || e.getSettingValue().isBlank()) {
            throw new BusinessException("setting_value is required");
        }
    }
}
