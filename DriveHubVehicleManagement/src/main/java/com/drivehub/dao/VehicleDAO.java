package com.drivehub.dao;

import com.drivehub.model.Car;
import com.drivehub.model.Motorcycle;
import com.drivehub.model.Truck;
import com.drivehub.model.Vehicle;
import com.drivehub.util.Database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class VehicleDAO {

    // =========================================================
    // ADD VEHICLE
    // =========================================================

    public boolean addVehicle(Vehicle vehicle) {

        String sql = """
                INSERT INTO vehicle
                (plate_number, make, model, vehicle_type, year,
                 color, fuel_type, status, description)
                VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)
                """;

        try (Connection connection = Database.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, vehicle.getPlateNumber());
            statement.setString(2, vehicle.getMake());
            statement.setString(3, vehicle.getModel());
            statement.setString(4, vehicle.getVehicleType());
            statement.setInt(5, vehicle.getYear());
            statement.setString(6, vehicle.getColor());
            statement.setString(7, vehicle.getFuelType());
            statement.setString(8, vehicle.getStatus());
            statement.setString(9, vehicle.getDescription());

            statement.executeUpdate();

            return true;

        } catch (SQLException e) {

            System.out.println("Error adding vehicle:");
            System.out.println(e.getMessage());

            return false;
        }
    }

    // =========================================================
    // GET ALL VEHICLES
    // =========================================================

    public List<Vehicle> getAllVehicles() {

        List<Vehicle> vehicles = new ArrayList<>();

        String sql = """
                SELECT *
                FROM vehicle
                ORDER BY vehicle_id
                """;

        try (Connection connection = Database.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet result = statement.executeQuery()) {

            while (result.next()) {

                Vehicle vehicle = createVehicleFromResult(result);

                vehicles.add(vehicle);
            }

        } catch (SQLException e) {

            System.out.println("Error retrieving vehicles:");
            System.out.println(e.getMessage());
        }

        return vehicles;
    }

    // =========================================================
    // GET VEHICLE BY ID
    // =========================================================

    public Vehicle getVehicleById(int vehicleId) {

        String sql = """
                SELECT *
                FROM vehicle
                WHERE vehicle_id = ?
                """;

        try (Connection connection = Database.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, vehicleId);

            try (ResultSet result = statement.executeQuery()) {

                if (result.next()) {
                    return createVehicleFromResult(result);
                }
            }

        } catch (SQLException e) {

            System.out.println("Error finding vehicle:");
            System.out.println(e.getMessage());
        }

        return null;
    }

    // =========================================================
    // SEARCH VEHICLES
    // =========================================================

    public List<Vehicle> searchVehicles(String keyword) {

        List<Vehicle> vehicles = new ArrayList<>();

        String sql = """
                SELECT *
                FROM vehicle
                WHERE plate_number LIKE ?
                   OR make LIKE ?
                   OR model LIKE ?
                   OR vehicle_type LIKE ?
                ORDER BY vehicle_id
                """;

        try (Connection connection = Database.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            String searchValue = "%" + keyword + "%";

            statement.setString(1, searchValue);
            statement.setString(2, searchValue);
            statement.setString(3, searchValue);
            statement.setString(4, searchValue);

            try (ResultSet result = statement.executeQuery()) {

                while (result.next()) {

                    vehicles.add(createVehicleFromResult(result));
                }
            }

        } catch (SQLException e) {

            System.out.println("Error searching vehicles:");
            System.out.println(e.getMessage());
        }

        return vehicles;
    }

    // =========================================================
    // UPDATE VEHICLE
    // =========================================================

    public boolean updateVehicle(Vehicle vehicle) {

        String sql = """
                UPDATE vehicle
                SET plate_number = ?,
                    make = ?,
                    model = ?,
                    vehicle_type = ?,
                    year = ?,
                    color = ?,
                    fuel_type = ?,
                    status = ?,
                    description = ?
                WHERE vehicle_id = ?
                """;

        try (Connection connection = Database.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, vehicle.getPlateNumber());
            statement.setString(2, vehicle.getMake());
            statement.setString(3, vehicle.getModel());
            statement.setString(4, vehicle.getVehicleType());
            statement.setInt(5, vehicle.getYear());
            statement.setString(6, vehicle.getColor());
            statement.setString(7, vehicle.getFuelType());
            statement.setString(8, vehicle.getStatus());
            statement.setString(9, vehicle.getDescription());
            statement.setInt(10, vehicle.getVehicleId());

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {

            System.out.println("Error updating vehicle:");
            System.out.println(e.getMessage());

            return false;
        }
    }

    // =========================================================
    // DELETE VEHICLE
    // =========================================================

    public boolean deleteVehicle(int vehicleId) {

        String sql = """
                DELETE FROM vehicle
                WHERE vehicle_id = ?
                """;

        try (Connection connection = Database.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, vehicleId);

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {

            System.out.println("Error deleting vehicle:");
            System.out.println(e.getMessage());

            return false;
        }
    }

    // =========================================================
    // CREATE VEHICLE OBJECT FROM DATABASE RECORD
    // =========================================================

    private Vehicle createVehicleFromResult(ResultSet result)
            throws SQLException {

        int vehicleId = result.getInt("vehicle_id");
        String plateNumber = result.getString("plate_number");
        String make = result.getString("make");
        String model = result.getString("model");
        String vehicleType = result.getString("vehicle_type");
        int year = result.getInt("year");
        String color = result.getString("color");
        String fuelType = result.getString("fuel_type");
        String status = result.getString("status");
        String description = result.getString("description");

        switch (vehicleType.toLowerCase()) {

            case "car":
                return new Car(
                        vehicleId,
                        plateNumber,
                        make,
                        model,
                        year,
                        color,
                        fuelType,
                        status,
                        description
                );

            case "truck":
                return new Truck(
                        vehicleId,
                        plateNumber,
                        make,
                        model,
                        year,
                        color,
                        fuelType,
                        status,
                        description
                );

            case "motorcycle":
                return new Motorcycle(
                        vehicleId,
                        plateNumber,
                        make,
                        model,
                        year,
                        color,
                        fuelType,
                        status,
                        description
                );

            default:
                throw new SQLException(
                        "Unknown vehicle type: " + vehicleType
                );
        }
    }public boolean updateVehicleStatus(int vehicleId, String status) {

    String sql = """
            UPDATE vehicle
            SET status = ?
            WHERE vehicle_id = ?
            """;

    try (Connection connection = Database.getConnection();
         PreparedStatement statement =
                 connection.prepareStatement(sql)) {

        statement.setString(1, status);
        statement.setInt(2, vehicleId);

        return statement.executeUpdate() > 0;

    } catch (SQLException e) {

        System.out.println("Error updating vehicle status:");
        System.out.println(e.getMessage());

        return false;
    }
}
}