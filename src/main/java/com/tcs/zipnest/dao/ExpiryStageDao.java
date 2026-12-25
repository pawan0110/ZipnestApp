package com.tcs.zipnest.dao;

import com.tcs.zipnest.entity.ExpiryStage;
import com.tcs.zipnest.enums.ExpiryStageCode;
import java.util.List;
import java.util.Optional;

public interface ExpiryStageDao extends CrudDao<ExpiryStage, ExpiryStageCode> {
    /** Create */
    @Override
    ExpiryStage insert(ExpiryStage entity);

    /** Read one */
    @Override
    Optional<ExpiryStage> findById(ExpiryStageCode id);

    /** Read all */
    @Override
    List<ExpiryStage> findAll();

    /** Update */
    @Override
    boolean update(ExpiryStage entity);

    /** Delete */
    @Override
    boolean deleteById(ExpiryStageCode id);
}
