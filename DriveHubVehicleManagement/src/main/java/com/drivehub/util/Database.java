package com.drivehub.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Database {

    private static final String URL = "jdbc:sqlite:drivehub.db";

    private Database() {
        // Prevent creating objects of this class
    }

    public static Connection getConnection() throws SQLException {

        Connection connection = DriverManager.getConnection(URL);

        // Enable foreign-key enforcement
        try (Statement statement = connection.createStatement()) {
            statement.execute("PRAGMA foreign_keys = ON");
        }

        return connection;
    }

    public static void testConnection() {

        try (Connection connection = getConnection()) {

            if (connection != null) {

                System.out.println("================================");
                System.out.println("DriveHub Database Connected!");
                System.out.println("SQLite connection successful.");
                System.out.println("Foreign keys enabled.");
                System.out.println("================================");
            }

        } catch (SQLException e) {

            System.out.println("Database connection failed!");
            System.out.println(e.getMessage());
        }
    }
}