package com.drivehub.util;

public class TestDatabase {

    public static void main(String[] args) {

        System.out.println("Starting DriveHub...");

        Database.testConnection();

        DatabaseInitializer.initializeDatabase();

        System.out.println("DriveHub database setup completed.");
    }
}