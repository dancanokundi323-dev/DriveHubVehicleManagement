package com.drivehub.util;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseInitializer {

    public static void initializeDatabase() {

        String vehicleTable = """
                CREATE TABLE IF NOT EXISTS vehicle (
                    vehicle_id INTEGER PRIMARY KEY AUTOINCREMENT,
                    plate_number TEXT NOT NULL UNIQUE,
                    make TEXT NOT NULL,
                    model TEXT NOT NULL,
                    vehicle_type TEXT NOT NULL,
                    year INTEGER,
                    color TEXT,
                    fuel_type TEXT,
                    status TEXT DEFAULT 'Available',
                    description TEXT
                )
                """;

        String driverTable = """
                CREATE TABLE IF NOT EXISTS driver (
                    driver_id INTEGER PRIMARY KEY AUTOINCREMENT,
                    full_name TEXT NOT NULL,
                    phone TEXT NOT NULL,
                    license_number TEXT NOT NULL UNIQUE,
                    status TEXT DEFAULT 'Available'
                )
                """;

        String bookingTable = """
                CREATE TABLE IF NOT EXISTS booking (
                    booking_id INTEGER PRIMARY KEY AUTOINCREMENT,
                    vehicle_id INTEGER NOT NULL,
                    driver_id INTEGER NOT NULL,
                    start_date TEXT NOT NULL,
                    end_date TEXT NOT NULL,
                    purpose TEXT,
                    status TEXT DEFAULT 'Pending',

                    FOREIGN KEY (vehicle_id)
                    REFERENCES vehicle(vehicle_id),

                    FOREIGN KEY (driver_id)
                    REFERENCES driver(driver_id)
                )
                """;

        String maintenanceTable = """
                CREATE TABLE IF NOT EXISTS maintenance (
                    maintenance_id INTEGER PRIMARY KEY AUTOINCREMENT,
                    vehicle_id INTEGER NOT NULL,
                    service_type TEXT NOT NULL,
                    service_date TEXT NOT NULL,
                    description TEXT,
                    cost REAL DEFAULT 0,
                    status TEXT DEFAULT 'Pending',

                    FOREIGN KEY (vehicle_id)
                    REFERENCES vehicle(vehicle_id)
                )
                """;

        try (Connection connection = Database.getConnection();
             Statement statement = connection.createStatement()) {

            statement.execute(vehicleTable);
            statement.execute(driverTable);
            statement.execute(bookingTable);
            statement.execute(maintenanceTable);

            System.out.println("--------------------------------");
            System.out.println("DriveHub Database Initialized!");
            System.out.println("Vehicle table created.");
            System.out.println("Driver table created.");
            System.out.println("Booking table created.");
            System.out.println("Maintenance table created.");
            System.out.println("--------------------------------");

        } catch (SQLException e) {

            System.out.println("Database initialization failed!");
            e.printStackTrace();
        }
    }
}