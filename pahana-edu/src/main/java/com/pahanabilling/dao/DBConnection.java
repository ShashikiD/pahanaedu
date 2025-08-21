package com.pahanabilling.dao;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Properties;

public final class DBConnection {
    private static String URL;
    private static String USER;
    private static String PASS;
    private static boolean INIT = false;

    private DBConnection() {}

    private static synchronized void init() {
        if (INIT) return;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver"); // MySQL 8+
            Properties p = new Properties();
            try (InputStream in = DBConnection.class.getClassLoader().getResourceAsStream("jdbc.properties")) {
                if (in != null) p.load(in);
            }
            // ✅ default to the correct schema
            String defaultUrl = "jdbc:mysql://localhost:3306/pahanaedu"
                    + "?useSSL=false&useUnicode=true&characterEncoding=UTF-8&serverTimezone=UTC";
            URL  = System.getenv().getOrDefault("JDBC_URL",  p.getProperty("jdbc.url",  defaultUrl));
            USER = System.getenv().getOrDefault("JDBC_USER", p.getProperty("jdbc.user", "root"));
            PASS = System.getenv().getOrDefault("JDBC_PASS", p.getProperty("jdbc.pass", ""));
            INIT = true;
        } catch (Exception e) {
            throw new DaoException("Failed to initialize DB connection", e);
        }
    }

    public static Connection get() {
        init();
        try {
            return DriverManager.getConnection(URL, USER, PASS);
        } catch (Exception e) {
            throw new DaoException("DB connect error: " + e.getMessage(), e);
        }
    }

    // (Optional) if you prefer a friendlier name, keep both:
    public static Connection getConnection() { return get(); }
}
