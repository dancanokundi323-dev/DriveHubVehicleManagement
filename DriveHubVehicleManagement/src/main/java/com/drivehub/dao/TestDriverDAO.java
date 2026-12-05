package com.drivehub.dao;

import com.drivehub.model.Driver;

import java.util.List;

public class TestDriverDAO {

    public static void main(String[] args) {

        DriverDAO driverDAO = new DriverDAO();

        System.out.println("======================================");
        System.out.println("        DRIVEHUB DRIVER DAO TEST");
        System.out.println("======================================");


        // ==============================
        // CREATE DRIVERS
        // ==============================

        Driver driver1 = new Driver(
                0,
                "John Otieno",
                "0712345678",
                "DL10001",
                "Available"
        );

        Driver driver2 = new Driver(
                0,
                "Mary Achieng",
                "0723456789",
                "DL10002",
                "Available"
        );

        Driver driver3 = new Driver(
                0,
                "Peter Ouma",
                "0734567890",
                "DL10003",
                "Available"
        );


        // ==============================
        // ADD DRIVERS
        // ==============================

        System.out.println("\nAdding drivers...");

        System.out.println(
                "Driver 1 added: "
                + driverDAO.addDriver(driver1)
        );

        System.out.println(
                "Driver 2 added: "
                + driverDAO.addDriver(driver2)
        );

        System.out.println(
                "Driver 3 added: "
                + driverDAO.addDriver(driver3)
        );


        // ==============================
        // DISPLAY ALL DRIVERS
        // ==============================

        System.out.println("\nAll drivers:");

        List<Driver> drivers =
                driverDAO.getAllDrivers();

        for (Driver driver : drivers) {

            System.out.println(
                    driver.getDriverId()
                    + " | "
                    + driver.getFullName()
                    + " | "
                    + driver.getPhone()
                    + " | "
                    + driver.getLicenseNumber()
                    + " | "
                    + driver.getStatus()
            );
        }


        // ==============================
        // SEARCH DRIVER
        // ==============================

        System.out.println("\nSearching for John:");

        List<Driver> searchResults =
                driverDAO.searchDrivers("John");

        for (Driver driver : searchResults) {

            System.out.println(
                    driver.getDriverId()
                    + " | "
                    + driver.getFullName()
                    + " | "
                    + driver.getLicenseNumber()
            );
        }


        // ==============================
        // FIND DRIVER BY ID
        // ==============================

        System.out.println("\nFinding driver with ID 1:");

        Driver foundDriver =
                driverDAO.getDriverById(1);

        if (foundDriver != null) {

            System.out.println(
                    "Found: "
                    + foundDriver.getFullName()
                    + " | "
                    + foundDriver.getPhone()
            );

        } else {

            System.out.println("Driver not found.");
        }


        System.out.println("\n======================================");
        System.out.println("Driver DAO test completed.");
        System.out.println("======================================");
    }
}