package com.tcs.zipnest.test;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import com.tcs.zipnest.config.DBConnection;

/** Loads the full ZipnestDB.sql script (schema + demo data). Safe to run again: skips if already loaded. */
public class RunScript {
    public static void main(String[] args) throws Exception {
        try (Connection con = DBConnection.get();
             Statement st = con.createStatement()) {
            if (exists(st, "SELECT to_regclass('users') IS NOT NULL")) {
                System.out.println("zipnestDB already loaded, skipped");
            } else {
                con.setAutoCommit(true);
                st.execute(read("zipnestDB.sql"));
                System.out.println("Commerce_and_Dark_Store_Services loaded (schema + demo data)");
            }

            System.out.println("DONE");
        }
    }

    private static String read(String name) throws Exception {
        try (InputStream in = RunScript.class.getResourceAsStream("/" + name)) {
            return new String(in.readAllBytes(), StandardCharsets.UTF_8);
        }
    }

    private static boolean exists(Statement st, String sql) throws Exception {
        try (ResultSet rs = st.executeQuery(sql)) {
            return rs.next() && rs.getBoolean(1);
        }
    }
}
