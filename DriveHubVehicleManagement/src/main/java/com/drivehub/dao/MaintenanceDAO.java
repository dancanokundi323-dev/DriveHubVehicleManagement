package com.drivehub.dao;

import com.drivehub.model.MaintenanceRecord;
import com.drivehub.util.Database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class MaintenanceDAO {

    // =========================================================
    // ADD MAINTENANCE
    // =========================================================

    public boolean addMaintenance(
            MaintenanceRecord maintenance) {

        String sql = """
                INSERT INTO maintenance
                (
                    vehicle_id,
                    service_type,
                    service_date,
                    description,
                    cost,
                    status
                )
                VALUES (?, ?, ?, ?, ?, ?)
                """;

        try (Connection connection =
                     Database.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(
                    1,
                    maintenance.getVehicleId()
            );

            statement.setString(
                    2,
                    maintenance.getServiceType()
            );

            statement.setString(
                    3,
                    maintenance.getServiceDate()
            );

            statement.setString(
                    4,
                    maintenance.getDescription()
            );

            statement.setDouble(
                    5,
                    maintenance.getCost()
            );

            statement.setString(
                    6,
                    maintenance.getStatus()
            );

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {

            System.out.println(
                    "Error adding maintenance:"
            );

            System.out.println(e.getMessage());

            return false;
        }
    }


    // =========================================================
    // GET ALL MAINTENANCE
    // =========================================================

    public List<MaintenanceRecord>
    getAllMaintenance() {

        List<MaintenanceRecord> records =
                new ArrayList<>();

        String sql = """
                SELECT *
                FROM maintenance
                ORDER BY maintenance_id DESC
                """;

        try (Connection connection =
                     Database.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql);
             ResultSet resultSet =
                     statement.executeQuery()) {

            while (resultSet.next()) {

                records.add(
                        createMaintenanceFromResult(
                                resultSet
                        )
                );
            }

        } catch (SQLException e) {

            System.out.println(
                    "Error retrieving maintenance:"
            );

            System.out.println(e.getMessage());
        }

        return records;
    }


    // =========================================================
    // GET MAINTENANCE BY ID
    // =========================================================

    public MaintenanceRecord
    getMaintenanceById(
            int maintenanceId) {

        String sql = """
                SELECT *
                FROM maintenance
                WHERE maintenance_id = ?
                """;

        try (Connection connection =
                     Database.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(
                    1,
                    maintenanceId
            );

            try (ResultSet resultSet =
                         statement.executeQuery()) {

                if (resultSet.next()) {

                    return createMaintenanceFromResult(
                            resultSet
                    );
                }
            }

        } catch (SQLException e) {

            System.out.println(
                    "Error retrieving maintenance:"
            );

            System.out.println(e.getMessage());
        }

        return null;
    }


    // =========================================================
    // SEARCH MAINTENANCE
    // =========================================================

    public List<MaintenanceRecord>
    searchMaintenance(
            String keyword) {

        List<MaintenanceRecord> records =
                new ArrayList<>();

        String sql = """
                SELECT *
                FROM maintenance
                WHERE service_type LIKE ?
                   OR description LIKE ?
                   OR status LIKE ?
                ORDER BY maintenance_id DESC
                """;

        try (Connection connection =
                     Database.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            String search =
                    "%" + keyword + "%";

            statement.setString(1, search);
            statement.setString(2, search);
            statement.setString(3, search);

            try (ResultSet resultSet =
                         statement.executeQuery()) {

                while (resultSet.next()) {

                    records.add(
                            createMaintenanceFromResult(
                                    resultSet
                            )
                    );
                }
            }

        } catch (SQLException e) {

            System.out.println(
                    "Error searching maintenance:"
            );

            System.out.println(e.getMessage());
        }

        return records;
    }


    // =========================================================
    // GET MAINTENANCE BY VEHICLE
    // =========================================================

    public List<MaintenanceRecord>
    getMaintenanceByVehicle(
            int vehicleId) {

        List<MaintenanceRecord> records =
                new ArrayList<>();

        String sql = """
                SELECT *
                FROM maintenance
                WHERE vehicle_id = ?
                ORDER BY maintenance_id DESC
                """;

        try (Connection connection =
                     Database.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(
                    1,
                    vehicleId
            );

            try (ResultSet resultSet =
                         statement.executeQuery()) {

                while (resultSet.next()) {

                    records.add(
                            createMaintenanceFromResult(
                                    resultSet
                            )
                    );
                }
            }

        } catch (SQLException e) {

            System.out.println(
                    "Error retrieving vehicle maintenance:"
            );

            System.out.println(e.getMessage());
        }

        return records;
    }


    // =========================================================
    // UPDATE MAINTENANCE
    // =========================================================

    public boolean updateMaintenance(
            MaintenanceRecord maintenance) {

        String sql = """
                UPDATE maintenance
                SET vehicle_id = ?,
                    service_type = ?,
                    service_date = ?,
                    description = ?,
                    cost = ?,
                    status = ?
                WHERE maintenance_id = ?
                """;

        try (Connection connection =
                     Database.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(
                    1,
                    maintenance.getVehicleId()
            );

            statement.setString(
                    2,
                    maintenance.getServiceType()
            );

            statement.setString(
                    3,
                    maintenance.getServiceDate()
            );

            statement.setString(
                    4,
                    maintenance.getDescription()
            );

            statement.setDouble(
                    5,
                    maintenance.getCost()
            );

            statement.setString(
                    6,
                    maintenance.getStatus()
            );

            statement.setInt(
                    7,
                    maintenance.getMaintenanceId()
            );

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {

            System.out.println(
                    "Error updating maintenance:"
            );

            System.out.println(e.getMessage());

            return false;
        }
    }


    // =========================================================
    // UPDATE MAINTENANCE STATUS
    // =========================================================

    public boolean updateMaintenanceStatus(
            int maintenanceId,
            String status) {

        String sql = """
                UPDATE maintenance
                SET status = ?
                WHERE maintenance_id = ?
                """;

        try (Connection connection =
                     Database.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setString(
                    1,
                    status
            );

            statement.setInt(
                    2,
                    maintenanceId
            );

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {

            System.out.println(
                    "Error updating maintenance status:"
            );

            System.out.println(e.getMessage());

            return false;
        }
    }


    // =========================================================
    // DELETE MAINTENANCE
    // =========================================================

    public boolean deleteMaintenance(
            int maintenanceId) {

        String sql = """
                DELETE FROM maintenance
                WHERE maintenance_id = ?
                """;

        try (Connection connection =
                     Database.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(
                    1,
                    maintenanceId
            );

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {

            System.out.println(
                    "Error deleting maintenance:"
            );

            System.out.println(e.getMessage());

            return false;
        }
    }


    // =========================================================
    // TOTAL MAINTENANCE COST
    // =========================================================

    public double getTotalMaintenanceCost() {

        String sql = """
                SELECT COALESCE(
                    SUM(cost),
                    0
                )
                FROM maintenance
                """;

        try (Connection connection =
                     Database.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql);
             ResultSet resultSet =
                     statement.executeQuery()) {

            if (resultSet.next()) {

                return resultSet.getDouble(1);
            }

        } catch (SQLException e) {

            System.out.println(
                    "Error calculating maintenance cost:"
            );

            System.out.println(e.getMessage());
        }

        return 0.0;
    }


    // =========================================================
    // CREATE OBJECT FROM RESULT SET
    // =========================================================

    private MaintenanceRecord
    createMaintenanceFromResult(
            ResultSet resultSet)
            throws SQLException {

        MaintenanceRecord maintenance =
                new MaintenanceRecord();

        maintenance.setMaintenanceId(
                resultSet.getInt(
                        "maintenance_id"
                )
        );

        maintenance.setVehicleId(
                resultSet.getInt(
                        "vehicle_id"
                )
        );

        maintenance.setServiceType(
                resultSet.getString(
                        "service_type"
                )
        );

        maintenance.setServiceDate(
                resultSet.getString(
                        "service_date"
                )
        );

        maintenance.setDescription(
                resultSet.getString(
                        "description"
                )
        );

        maintenance.setCost(
                resultSet.getDouble(
                        "cost"
                )
        );

        maintenance.setStatus(
                resultSet.getString(
                        "status"
                )
        );

        return maintenance;
    }
}