
package com.eventmanager.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class Database {

    private Database() {
    }

    public static Connection getConnection() throws SQLException {

        String url = System.getenv().getOrDefault(
            "DB_URL",
            "jdbc:mysql://localhost:3306/event_management?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true"
        );

        String user = System.getenv().getOrDefault(
            "DB_USER",
            "javauser"
        );

        String password = System.getenv().getOrDefault(
            "DB_PASSWORD",
            "Java@12345"
        );

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException(
                "MySQL JDBC Driver not found. Check Maven dependencies.",
                e
            );
        }

        return DriverManager.getConnection(url, user, password);
    }
}
