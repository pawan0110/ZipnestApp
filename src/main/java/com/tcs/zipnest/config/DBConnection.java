package com.tcs.zipnest.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class DBConnection {
    private static final String URL = env("DB_URL", "jdbc:postgresql://localhost:5432/Commerce_and_Dark_Store_Services");
    private static final String USER = env("DB_USER", "postgres");
    private static final String PASSWORD = System.getenv("DB_PASSWORD");

    private DBConnection() {}

    public static Connection get() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    private static String env(String key, String fallback) {
        String value = System.getenv(key);
        return value == null ? fallback : value;
    }
}
