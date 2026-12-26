package com.tcs.zipnest.bo;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.lang.reflect.Proxy;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.tcs.zipnest.dao.NotificationDao;
import com.tcs.zipnest.entity.Notification;
import com.tcs.zipnest.exception.BusinessException;

class NotificationBOTest {

    private NotificationBO bo;

    @BeforeEach
    void setUp() {
        // fake DAO with no database: finds nothing, updates and deletes nothing
        NotificationDao dao = (NotificationDao) Proxy.newProxyInstance(NotificationDao.class.getClassLoader(),
                new Class<?>[] { NotificationDao.class }, (proxy, method, args) -> switch (method.getName()) {
                    case "findById" -> Optional.empty();
                    case "update", "deleteById" -> false;
                    default -> null;
                });
        bo = new NotificationBO(dao);
    }

    private Notification valid() {
        Notification e = new Notification();
        e.setUserId(1L);
        e.setType(com.tcs.zipnest.enums.NotificationType.values()[0]);
        e.setTitle("x");
        e.setMessage("x");
        return e;
    }

    @Test
    void addRejectsMissingNotification() {
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(null));
        assertEquals("Notification is missing", ex.getMessage());
    }

    @Test
    void addRejectsNullUserId() {
        Notification e = new Notification();
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(e));
        assertEquals("user_id is required", ex.getMessage());
    }

    @Test
    void addRejectsNullType() {
        Notification e = new Notification();
        e.setUserId(1L);
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(e));
        assertEquals("type is required", ex.getMessage());
    }

    @Test
    void addRejectsBlankTitle() {
        Notification e = new Notification();
        e.setUserId(1L);
        e.setType(com.tcs.zipnest.enums.NotificationType.values()[0]);
        e.setTitle(" ");
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(e));
        assertEquals("title is required", ex.getMessage());
    }

    @Test
    void addRejectsBlankMessage() {
        Notification e = new Notification();
        e.setUserId(1L);
        e.setType(com.tcs.zipnest.enums.NotificationType.values()[0]);
        e.setTitle("x");
        e.setMessage(" ");
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(e));
        assertEquals("message is required", ex.getMessage());
    }

    @Test
    void addAcceptsValidNotification() {
        Notification e = valid();
        assertDoesNotThrow(() -> bo.add(e));
    }

    @Test
    void getByIdRejectsUnknownId() {
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.getById(99L));
        assertEquals("Notification not found: 99", ex.getMessage());
    }

    @Test
    void modifyRejectsUnknownNotification() {
        Notification e = valid();
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.modify(e));
        assertEquals("Notification not found for update", ex.getMessage());
    }

    @Test
    void removeRejectsUnknownId() {
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.remove(99L));
        assertEquals("Notification not found: 99", ex.getMessage());
    }
}
