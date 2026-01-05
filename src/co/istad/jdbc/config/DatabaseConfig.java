package co.istad.jdbc.config;

import lombok.Getter;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DatabaseConfig {
    // get connection object for next step
    @Getter
    private static Connection conn;

    // initialize connection at the first time
    public static void init() {
        if (conn == null) {
            // Step 1. Load Driver of PostgreSQL
            try {
                Class.forName("org.postgresql.Driver");
            } catch (ClassNotFoundException e) {
                throw new RuntimeException(e);
            }

            // Step 2: Define connection URL
            String url = "jdbc:postgresql://localhost:5432/db_a01_e1";
            Properties info = new Properties();
            info.put("user", "postgres");
            info.put("password", "");

            try {
                conn = DriverManager.getConnection(url, info);
            } catch (SQLException e) {
                System.out.println("SQL error: " + e.getMessage());
                throw new RuntimeException(e);
            }
        }
    }
}
