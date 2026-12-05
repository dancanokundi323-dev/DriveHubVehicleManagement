package com.drivehub.dao;

import com.drivehub.model.MaintenanceRecord;

import java.util.List;

public class TestMaintenanceDAO {

    public static void main(String[] args) {

        MaintenanceDAO maintenanceDAO =
                new MaintenanceDAO();

        System.out.println("======================================");
        System.out.println("   DRIVEHUB MAINTENANCE DAO TEST");
        System.out.println("======================================");


        // ==============================
        // CREATE MAINTENANCE RECORDS
        // ==============================

        MaintenanceRecord record1 =
                new MaintenanceRecord(
                        0,
                        1,
                        "Oil Change",
                        "2026-09-30",
                        "Engine oil and filter changed",
                        8500.00,
                        "Completed"
                );

        MaintenanceRecord record2 =
                new MaintenanceRecord(
                        0,
                        2,
                        "Brake Service",
                        "2026-10-01",
                        "Brake pads inspected and replaced",
                        15000.00,
                        "Completed"
                );

        MaintenanceRecord record3 =
                new MaintenanceRecord(
                        0,
                        3,
                        "General Service",
                        "2026-10-02",
                        "General vehicle inspection",
                        10000.00,
                        "Pending"
                );


        // ==============================
        // ADD RECORDS
        // ==============================

        System.out.println("\nAdding maintenance records...");

        System.out.println(
                "Record 1 added: "
                + maintenanceDAO.addMaintenance(record1)
        );

        System.out.println(
                "Record 2 added: "
                + maintenanceDAO.addMaintenance(record2)
        );

        System.out.println(
                "Record 3 added: "
                + maintenanceDAO.addMaintenance(record3)
        );


        // ==============================
        // DISPLAY ALL RECORDS
        // ==============================

        System.out.println("\nAll maintenance records:");

        List<MaintenanceRecord> records =
                maintenanceDAO.getAllMaintenance();

        for (MaintenanceRecord record : records) {

            System.out.println(
                    record.getMaintenanceId()
                    + " | Vehicle: "
                    + record.getVehicleId()
                    + " | "
                    + record.getServiceType()
                    + " | "
                    + record.getServiceDate()
                    + " | KSh "
                    + record.getCost()
                    + " | "
                    + record.getStatus()
            );
        }


        // ==============================
        // SEARCH
        // ==============================

        System.out.println("\nSearching for Oil:");

        List<MaintenanceRecord> searchResults =
                maintenanceDAO.searchMaintenance("Oil");

        for (MaintenanceRecord record :
                searchResults) {

            System.out.println(
                    record.getMaintenanceId()
                    + " | "
                    + record.getServiceType()
                    + " | KSh "
                    + record.getCost()
            );
        }


        // ==============================
        // FIND BY ID
        // ==============================

        System.out.println("\nFinding maintenance ID 1:");

        MaintenanceRecord foundRecord =
                maintenanceDAO.getMaintenanceById(1);

        if (foundRecord != null) {

            System.out.println(
                    "Found: "
                    + foundRecord.getServiceType()
                    + " | KSh "
                    + foundRecord.getCost()
            );

        } else {

            System.out.println(
                    "Maintenance record not found."
            );
        }


        // ==============================
        // VEHICLE MAINTENANCE
        // ==============================

        System.out.println(
                "\nMaintenance for vehicle ID 1:"
        );

        List<MaintenanceRecord> vehicleRecords =
                maintenanceDAO.getMaintenanceByVehicle(1);

        for (MaintenanceRecord record :
                vehicleRecords) {

            System.out.println(
                    record.getServiceType()
                    + " | "
                    + record.getServiceDate()
                    + " | KSh "
                    + record.getCost()
            );
        }


        // ==============================
        // TOTAL COST
        // ==============================

        double totalCost =
                maintenanceDAO.getTotalMaintenanceCost();

        System.out.println(
                "\nTotal maintenance cost: KSh "
                + totalCost
        );


        System.out.println("\n======================================");
        System.out.println(
                "Maintenance DAO test completed."
        );
        System.out.println("======================================");
    }
}