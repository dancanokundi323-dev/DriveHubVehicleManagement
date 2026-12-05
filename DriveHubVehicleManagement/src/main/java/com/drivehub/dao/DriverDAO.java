package com.drivehub.dao;

import com.drivehub.model.Driver;
import com.drivehub.util.Database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DriverDAO {

    // ==============================
    // ADD DRIVER
    // ==============================
    public boolean addDriver(Driver driver) {

        String sql = """
                INSERT INTO driver
                (full_name, phone, license_number, status)
                VALUES (?, ?, ?, ?)
                """;

        try (Connection connection = Database.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setString(1, driver.getFullName());
            statement.setString(2, driver.getPhone());
            statement.setString(3, driver.getLicenseNumber());
            statement.setString(4, driver.getStatus());

            statement.executeUpdate();

            return true;

        } catch (SQLException e) {

            System.out.println("Error adding driver:");
            System.out.println(e.getMessage());

            return false;
        }
    }


    // ==============================
    // GET ALL DRIVERS
    // ==============================
    public List<Driver> getAllDrivers() {

        List<Driver> drivers = new ArrayList<>();

        String sql = """
                SELECT *
                FROM driver
                ORDER BY driver_id
                """;

        try (Connection connection = Database.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql);
             ResultSet result = statement.executeQuery()) {

            while (result.next()) {

                Driver driver = createDriverFromResult(result);

                drivers.add(driver);
            }

        } catch (SQLException e) {

            System.out.println("Error retrieving drivers:");
            System.out.println(e.getMessage());
        }

        return drivers;
    }


    // ==============================
    // GET DRIVER BY ID
    // ==============================
    public Driver getDriverById(int driverId) {

        String sql = """
                SELECT *
                FROM driver
                WHERE driver_id = ?
                """;

        try (Connection connection = Database.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, driverId);

            try (ResultSet result = statement.executeQuery()) {

                if (result.next()) {

                    return createDriverFromResult(result);
                }
            }

        } catch (SQLException e) {

            System.out.println("Error finding driver:");
            System.out.println(e.getMessage());
        }

        return null;
    }


    // ==============================
    // SEARCH DRIVERS
    // ==============================
    public List<Driver> searchDrivers(String keyword) {

        List<Driver> drivers = new ArrayList<>();

        String sql = """
                SELECT *
                FROM driver
                WHERE full_name LIKE ?
                   OR phone LIKE ?
                   OR license_number LIKE ?
                ORDER BY driver_id
                """;

        try (Connection connection = Database.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            String searchValue = "%" + keyword + "%";

            statement.setString(1, searchValue);
            statement.setString(2, searchValue);
            statement.setString(3, searchValue);

            try (ResultSet result = statement.executeQuery()) {

                while (result.next()) {

                    drivers.add(
                            createDriverFromResult(result)
                    );
                }
            }

        } catch (SQLException e) {

            System.out.println("Error searching drivers:");
            System.out.println(e.getMessage());
        }

        return drivers;
    }


    // ==============================
    // UPDATE DRIVER
    // ==============================
    public boolean updateDriver(Driver driver) {

        String sql = """
                UPDATE driver
                SET full_name = ?,
                    phone = ?,
                    license_number = ?,
                    status = ?
                WHERE driver_id = ?
                """;

        try (Connection connection = Database.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setString(1, driver.getFullName());
            statement.setString(2, driver.getPhone());
            statement.setString(3, driver.getLicenseNumber());
            statement.setString(4, driver.getStatus());
            statement.setInt(5, driver.getDriverId());

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {

            System.out.println("Error updating driver:");
            System.out.println(e.getMessage());

            return false;
        }
    }


    // ==============================
    // DELETE DRIVER
    // ==============================
    public boolean deleteDriver(int driverId) {

        String sql = """
                DELETE FROM driver
                WHERE driver_id = ?
                """;

        try (Connection connection = Database.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, driverId);

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {

            System.out.println("Error deleting driver:");
            System.out.println(e.getMessage());

            return false;
        }
    }


    // ==============================
    // CREATE DRIVER FROM DATABASE
    // ==============================
    private Driver createDriverFromResult(ResultSet result)
            throws SQLException {

        int driverId =
                result.getInt("driver_id");

        String fullName =
                result.getString("full_name");

        String phone =
                result.getString("phone");

        String licenseNumber =
                result.getString("license_number");

        String status =
                result.getString("status");

        return new Driver(
                driverId,
                fullName,
                phone,
                licenseNumber,
                status
        );
    }
}