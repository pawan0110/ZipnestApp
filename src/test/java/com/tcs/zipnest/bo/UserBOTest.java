package com.tcs.zipnest.bo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.tcs.zipnest.entity.User;
import com.tcs.zipnest.exception.BusinessException;

class UserBOTest {

    private UserBO bo;

    @BeforeEach
    void setUp() {
        bo = new UserBO(null);
    }

    @Test
    void addRejectsMissingUser() {
        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(null));
        assertEquals("User is missing", ex.getMessage());
    }

    @Test
    void addRejectsBlankName() {
        User u = new User();
        u.setFullName(" ");

        BusinessException ex = assertThrows(BusinessException.class, () -> bo.add(u));
        assertEquals("full_name is required", ex.getMessage());
    }
}