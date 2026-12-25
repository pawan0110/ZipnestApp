package com.tcs.zipnest.test;

import com.tcs.zipnest.config.DBConnection;
import com.tcs.zipnest.dao.jdbc.JdbcUserDao;
import com.tcs.zipnest.entity.User;

import java.sql.Connection;

/** Prints all rows from the users table via the DAO layer. */
public class ShowUsers {
    public static void main(String[] args) throws Exception {
        try (Connection con = DBConnection.get()) {
            JdbcUserDao users = new JdbcUserDao(con);
            for (User u : users.findAll()) {
                System.out.printf("%d | %-15s | %s | %-10s | %s%n",
                        u.getId(), u.getFullName(), u.getMobile(),
                        u.getRole(), u.getStatus());
            }
        }
    }
}