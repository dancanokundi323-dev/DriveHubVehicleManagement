package com.drivehub.service;

import com.drivehub.model.Booking;
import com.drivehub.model.Vehicle;

public class TestFleetManager {

    public static void main(String[] args) {

        System.out.println("======================================");
        System.out.println("       DRIVEHUB FLEET MANAGER");
        System.out.println("              TEST");
        System.out.println("======================================");


        // ==========================================
        // CREATE FLEET MANAGER
        // ==========================================

        FleetManager manager =
                new FleetManager();


        // ==========================================
        // VEHICLE TEST
        // ==========================================

        System.out.println("\n--- VEHICLE DATA ---");

        System.out.println(
                "Total vehicles: "
                + manager.getVehicleCount()
        );

        for (Vehicle vehicle :
                manager.getVehicles()) {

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


        // ==========================================
        // HASHMAP TEST
        // ==========================================

        System.out.println("\n--- HASHMAP TEST ---");

        Vehicle vehicle =
                manager.findVehicleById(1);

        if (vehicle != null) {

            System.out.println(
                    "Vehicle found using HashMap:"
            );

            System.out.println(
                    vehicle.getPlateNumber()
                    + " | "
                    + vehicle.getMake()
                    + " "
                    + vehicle.getModel()
            );

        } else {

            System.out.println(
                    "Vehicle ID 1 not found."
            );
        }


        // ==========================================
        // DRIVER TEST
        // ==========================================

        System.out.println("\n--- DRIVER DATA ---");

        System.out.println(
                "Total drivers: "
                + manager.getDriverCount()
        );


        // ==========================================
        // BOOKING TEST
        // ==========================================

        System.out.println("\n--- BOOKING DATA ---");

        System.out.println(
                "Total bookings: "
                + manager.getBookingCount()
        );

        System.out.println(
                "Pending bookings: "
                + manager.getPendingBookingCount()
        );


        // ==========================================
        // QUEUE TEST
        // ==========================================

        System.out.println("\n--- QUEUE TEST ---");

        Booking nextBooking =
                manager.getNextPendingBooking();

        if (nextBooking != null) {

            System.out.println(
                    "Next pending booking:"
            );

            System.out.println(
                    "Booking #"
                    + nextBooking.getBookingId()
                    + " | Purpose: "
                    + nextBooking.getPurpose()
            );

        } else {

            System.out.println(
                    "No pending bookings."
            );
        }


        // ==========================================
        // MAINTENANCE TEST
        // ==========================================

        System.out.println("\n--- MAINTENANCE DATA ---");

        System.out.println(
                "Maintenance records: "
                + manager.getMaintenanceCount()
        );

        System.out.println(
                "Total maintenance cost: KSh "
                + manager.getTotalMaintenanceCost()
        );


        // ==========================================
        // STACK TEST
        // ==========================================

        System.out.println("\n--- STACK TEST ---");

        System.out.println(
                "Last action:"
        );

        System.out.println(
                manager.getLastAction()
        );

        System.out.println(
                "Action history size: "
                + manager.getActionHistorySize()
        );


        // ==========================================
        // STATUS TEST
        // ==========================================

        System.out.println("\n--- STATUS STATISTICS ---");

        System.out.println(
                "Available vehicles: "
                + manager.countVehiclesByStatus(
                        "Available"
                )
        );

        System.out.println(
                "Available drivers: "
                + manager.countDriversByStatus(
                        "Available"
                )
        );

        System.out.println(
                "Pending bookings: "
                + manager.countBookingsByStatus(
                        "Pending"
                )
        );


        // ==========================================
        // FINISHED
        // ==========================================

        System.out.println("\n======================================");
        System.out.println(
                "FleetManager test completed."
        );
        System.out.println("======================================");
    }
}