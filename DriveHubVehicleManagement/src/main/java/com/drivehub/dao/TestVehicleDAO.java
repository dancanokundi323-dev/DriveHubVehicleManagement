package com.drivehub.dao;

import com.drivehub.model.Car;
import com.drivehub.model.Motorcycle;
import com.drivehub.model.Truck;
import com.drivehub.model.Vehicle;

import java.util.List;

public class TestVehicleDAO {

    public static void main(String[] args) {

        VehicleDAO vehicleDAO = new VehicleDAO();

        System.out.println("======================================");
        System.out.println("       DRIVEHUB VEHICLE DAO TEST");
        System.out.println("======================================");

        // -----------------------------------------------------
        // 1. ADD VEHICLES
        // -----------------------------------------------------

        Vehicle car = new Car(
                0,
                "KDA 111A",
                "Toyota",
                "Corolla",
                2022,
                "White",
                "Petrol",
                "Available",
                "Company transport car"
        );

        Vehicle truck = new Truck(
                0,
                "KDB 222B",
                "Isuzu",
                "NPR",
                2021,
                "Blue",
                "Diesel",
                "Available",
                "Delivery truck"
        );

        Vehicle motorcycle = new Motorcycle(
                0,
                "KDC 333C",
                "Honda",
                "CB125",
                2023,
                "Black",
                "Petrol",
                "Available",
                "Delivery motorcycle"
        );

        System.out.println("\nAdding vehicles...");

        System.out.println(
                "Car added: " +
                vehicleDAO.addVehicle(car)
        );

        System.out.println(
                "Truck added: " +
                vehicleDAO.addVehicle(truck)
        );

        System.out.println(
                "Motorcycle added: " +
                vehicleDAO.addVehicle(motorcycle)
        );

        // -----------------------------------------------------
        // 2. DISPLAY ALL VEHICLES
        // -----------------------------------------------------

        System.out.println("\nAll vehicles:");

        List<Vehicle> vehicles =
                vehicleDAO.getAllVehicles();

        for (Vehicle vehicle : vehicles) {

            System.out.println(
                    vehicle.getVehicleId()
                    + " | "
                    + vehicle.getVehicleType()
                    + " | "
                    + vehicle.getPlateNumber()
                    + " | "
                    + vehicle.getMake()
                    + " "
                    + vehicle.getModel()
            );
        }

        // -----------------------------------------------------
        // 3. SEARCH
        // -----------------------------------------------------

        System.out.println("\nSearching for Toyota:");

        List<Vehicle> searchResults =
                vehicleDAO.searchVehicles("Toyota");

        for (Vehicle vehicle : searchResults) {

            System.out.println(
                    vehicle.getPlateNumber()
                    + " | "
                    + vehicle.getMake()
                    + " "
                    + vehicle.getModel()
            );
        }

        System.out.println("\n======================================");
        System.out.println("Vehicle DAO test completed.");
        System.out.println("======================================");
    }
}