package config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DataSourceConfig {

    private static Connection conn;

    public static Connection getConnection(){
        return conn;
    }

    public static void init() {
        if (conn == null) {
            // 1. Load Driver
            try {
                Class.forName("org.postgresql.Driver");
            }catch (ClassNotFoundException e) {
                System.out.println("Driver not found");
            }


            String url = "jdbc:postgresql://localhost:5223/postgres";
            Properties info = new Properties();
            info.put("user", "jdbc");
            info.put("password", "123");

            try {
                conn = DriverManager.getConnection(url, info);
            } catch (SQLException e) {
                System.out.println("Connection Failed!" + e.getMessage());
                throw new RuntimeException(e);
            }

        }
    }
}
