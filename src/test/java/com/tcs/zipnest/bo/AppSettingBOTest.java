package com.tcs.zipnest.bo;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.lang.reflect.Proxy;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.tcs.zipnest.dao.AppSettingDao;
import com.tcs.zipnest.entity.AppSetting;
import com.tcs.zipnest.exception.BusinessException;

class AppSettingBOTest {

    private AppSettingBO bo;

    @BeforeEach
    void setUp() {
        // fake DAO with no database: finds nothing, updates and deletes nothing
        AppSettingDao dao = (AppSettingDao) Proxy.newProxyInstance(AppSettingDao.class.getClassLoader(),
                new Class<?>[] { AppSettingDao.class }, (proxy, method, args) -> switch (method.getName()) {
                    case "findById" -> Optional.empty();
                    case "update", "deleteById" -> false;
                    default -> null;
                });
        bo = new AppSettingBO(dao);
    }

    private AppSetting valid() {
        AppSetting e = new AppSetting();
        e.setSettingKey("x");
        e.setSettingValue("x");
        return e;
    }

    @Test
    void addRejectsMissingAppSetting() {
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(null));
        assertEquals("AppSetting is missing", ex.getMessage());
    }

    @Test
    void addRejectsBlankSettingKey() {
        AppSetting e = new AppSetting();
        e.setSettingKey(" ");
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(e));
        assertEquals("setting_key is required", ex.getMessage());
    }

    @Test
    void addRejectsBlankSettingValue() {
        AppSetting e = new AppSetting();
        e.setSettingKey("x");
        e.setSettingValue(" ");
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(e));
        assertEquals("setting_value is required", ex.getMessage());
    }

    @Test
    void addAcceptsValidAppSetting() {
        AppSetting e = valid();
        assertDoesNotThrow(() -> bo.add(e));
    }

    @Test
    void getByIdRejectsUnknownId() {
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.getById("nope"));
        assertEquals("AppSetting not found: nope", ex.getMessage());
    }

    @Test
    void modifyRejectsUnknownAppSetting() {
        AppSetting e = valid();
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.modify(e));
        assertEquals("AppSetting not found for update", ex.getMessage());
    }

    @Test
    void removeRejectsUnknownId() {
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.remove("nope"));
        assertEquals("AppSetting not found: nope", ex.getMessage());
    }
}
