package com.drivehub.model;

public class TestModels {

    public static void main(String[] args) {

        // Vehicle
        Car car = new Car(
                1,
                "KDA 123A",
                "Toyota",
                "Corolla",
                2022,
                "White",
                "Petrol",
                "Available",
                "Company car"
        );

        // Driver
        Driver driver = new Driver(
                1,
                "John Otieno",
                "0712345678",
                "DL123456",
                "Available"
        );

        // Booking
        Booking booking = new Booking(
                1,
                car.getVehicleId(),
                driver.getDriverId(),
                "2026-10-01",
                "2026-10-05",
                "Business trip",
                "Confirmed"
        );

        // Maintenance
        MaintenanceRecord maintenance = new MaintenanceRecord(
                1,
                car.getVehicleId(),
                "Oil Change",
                "2026-09-30",
                "Engine oil and filter replacement",
                5000.00,
                "Completed"
        );

        System.out.println("======================================");
        System.out.println("       DRIVEHUB MODEL TEST");
        System.out.println("======================================");

        System.out.println("\nVEHICLE");
        System.out.println("Type: " + car.getVehicleType());
        System.out.println("Details: " + car);

        System.out.println("\nDRIVER");
        System.out.println("Name: " + driver.getFullName());
        System.out.println("Phone: " + driver.getPhone());
        System.out.println("License: " + driver.getLicenseNumber());

        System.out.println("\nBOOKING");
        System.out.println(booking);

        System.out.println("\nMAINTENANCE");
        System.out.println(maintenance);

        System.out.println("\n======================================");
        System.out.println("All model classes are working!");
        System.out.println("======================================");
    }
}