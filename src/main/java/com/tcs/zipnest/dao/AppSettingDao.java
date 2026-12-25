package com.tcs.zipnest.dao;

import com.tcs.zipnest.entity.AppSetting;
import java.util.List;
import java.util.Optional;

public interface AppSettingDao extends CrudDao<AppSetting, String> {
    /** Create */
    @Override
    AppSetting insert(AppSetting entity);

    /** Read one */
    @Override
    Optional<AppSetting> findById(String id);

    /** Read all */
    @Override
    List<AppSetting> findAll();

    /** Update */
    @Override
    boolean update(AppSetting entity);

    /** Delete */
    @Override
    boolean deleteById(String id);
}
