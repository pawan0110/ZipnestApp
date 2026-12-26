package com.tcs.zipnest.integration;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.sql.Connection;
import java.sql.SQLException;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.tcs.zipnest.bo.CategoryBO;
import com.tcs.zipnest.bo.CustomerBO;
import com.tcs.zipnest.bo.UserBO;
import com.tcs.zipnest.config.DBConnection;
import com.tcs.zipnest.dao.jdbc.JdbcCategoryDao;
import com.tcs.zipnest.dao.jdbc.JdbcCustomerDao;
import com.tcs.zipnest.dao.jdbc.JdbcUserDao;
import com.tcs.zipnest.entity.Category;
import com.tcs.zipnest.entity.Customer;
import com.tcs.zipnest.entity.User;
import com.tcs.zipnest.enums.UserRole;
import com.tcs.zipnest.exception.BusinessException;
import com.tcs.zipnest.exception.DaoException;

/** BO + DAO + real database. Every test is rolled back. */
class BOIntegrationIT {

    private Connection connection;
    private UserBO users;

    @BeforeEach
    void setUp() throws SQLException {
        connection = DBConnection.get();
        connection.setAutoCommit(false);
        users = new UserBO(new JdbcUserDao(connection));
    }

    @AfterEach
    void rollBack() throws SQLException {
        connection.rollback();
        connection.close();
    }

    @Test
    void categoryIsAddedChangedAndRemoved() {
        CategoryBO categories = new CategoryBO(new JdbcCategoryDao(connection));
        Category c = new Category();
        c.setName("IT category");
        Long id = categories.add(c).getId();

        c.setName("IT renamed");
        categories.modify(c);
        assertEquals("IT renamed", categories.getById(id).getName());

        categories.remove(id);
        assertThrows(BusinessException.class, () -> categories.getById(id));
    }

    @Test
    void customerIsLinkedToUser() {
        User user = users.add(newUser());
        CustomerBO customers = new CustomerBO(new JdbcCustomerDao(connection));
        Customer c = new Customer();
        c.setUserId(user.getId());
        customers.add(c);

        assertEquals(user.getId(), customers.getById(user.getId()).getUserId());
    }

    @Test
    void customerWithoutExistingUserIsRejected() {
        CustomerBO customers = new CustomerBO(new JdbcCustomerDao(connection));
        Customer c = new Customer();
        c.setUserId(-1L);

        assertThrows(DaoException.class, () -> customers.add(c));
    }

    @Test
    void duplicateMobileIsRejected() {
        users.add(newUser());
        User second = newUser();
        second.setEmail("it2@example.com");

        assertThrows(DaoException.class, () -> users.add(second));
    }

    private User newUser() {
        User u = new User();
        u.setFullName("IT User");
        u.setEmail("it1@example.com");
        u.setMobile("6999999901");
        u.setPasswordHash("test-hash");
        u.setRole(UserRole.CUSTOMER);
        return u;
    }
}
