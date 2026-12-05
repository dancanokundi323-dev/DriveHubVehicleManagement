package com.drivehub.dao;

import com.drivehub.model.Booking;
import com.drivehub.util.Database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class BookingDAO {

    // ==============================
    // ADD BOOKING
    // ==============================
    public boolean addBooking(Booking booking) {

        String sql = """
                INSERT INTO booking
                (vehicle_id, driver_id, start_date,
                 end_date, purpose, status)
                VALUES (?, ?, ?, ?, ?, ?)
                """;

        try (Connection connection = Database.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, booking.getVehicleId());
            statement.setInt(2, booking.getDriverId());
            statement.setString(3, booking.getStartDate());
            statement.setString(4, booking.getEndDate());
            statement.setString(5, booking.getPurpose());
            statement.setString(6, booking.getStatus());

            statement.executeUpdate();

            return true;

        } catch (SQLException e) {

            System.out.println("Error adding booking:");
            System.out.println(e.getMessage());

            return false;
        }
    }


    // ==============================
    // GET ALL BOOKINGS
    // ==============================
    public List<Booking> getAllBookings() {

        List<Booking> bookings = new ArrayList<>();

        String sql = """
                SELECT *
                FROM booking
                ORDER BY booking_id
                """;

        try (Connection connection = Database.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql);
             ResultSet result = statement.executeQuery()) {

            while (result.next()) {

                Booking booking =
                        createBookingFromResult(result);

                bookings.add(booking);
            }

        } catch (SQLException e) {

            System.out.println("Error retrieving bookings:");
            System.out.println(e.getMessage());
        }

        return bookings;
    }


    // ==============================
    // GET BOOKING BY ID
    // ==============================
    public Booking getBookingById(int bookingId) {

        String sql = """
                SELECT *
                FROM booking
                WHERE booking_id = ?
                """;

        try (Connection connection = Database.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, bookingId);

            try (ResultSet result = statement.executeQuery()) {

                if (result.next()) {

                    return createBookingFromResult(result);
                }
            }

        } catch (SQLException e) {

            System.out.println("Error finding booking:");
            System.out.println(e.getMessage());
        }

        return null;
    }


    // ==============================
    // SEARCH BOOKINGS
    // ==============================
    public List<Booking> searchBookings(String keyword) {

        List<Booking> bookings = new ArrayList<>();

        String sql = """
                SELECT *
                FROM booking
                WHERE purpose LIKE ?
                   OR status LIKE ?
                   OR start_date LIKE ?
                   OR end_date LIKE ?
                ORDER BY booking_id
                """;

        try (Connection connection = Database.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            String searchValue = "%" + keyword + "%";

            statement.setString(1, searchValue);
            statement.setString(2, searchValue);
            statement.setString(3, searchValue);
            statement.setString(4, searchValue);

            try (ResultSet result = statement.executeQuery()) {

                while (result.next()) {

                    bookings.add(
                            createBookingFromResult(result)
                    );
                }
            }

        } catch (SQLException e) {

            System.out.println("Error searching bookings:");
            System.out.println(e.getMessage());
        }

        return bookings;
    }


    // ==============================
    // GET BOOKINGS FOR VEHICLE
    // ==============================
    public List<Booking> getBookingsByVehicle(int vehicleId) {

        List<Booking> bookings = new ArrayList<>();

        String sql = """
                SELECT *
                FROM booking
                WHERE vehicle_id = ?
                ORDER BY booking_id
                """;

        try (Connection connection = Database.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, vehicleId);

            try (ResultSet result = statement.executeQuery()) {

                while (result.next()) {

                    bookings.add(
                            createBookingFromResult(result)
                    );
                }
            }

        } catch (SQLException e) {

            System.out.println(
                    "Error retrieving vehicle bookings:"
            );

            System.out.println(e.getMessage());
        }

        return bookings;
    }


    // ==============================
    // GET BOOKINGS FOR DRIVER
    // ==============================
    public List<Booking> getBookingsByDriver(int driverId) {

        List<Booking> bookings = new ArrayList<>();

        String sql = """
                SELECT *
                FROM booking
                WHERE driver_id = ?
                ORDER BY booking_id
                """;

        try (Connection connection = Database.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, driverId);

            try (ResultSet result = statement.executeQuery()) {

                while (result.next()) {

                    bookings.add(
                            createBookingFromResult(result)
                    );
                }
            }

        } catch (SQLException e) {

            System.out.println(
                    "Error retrieving driver bookings:"
            );

            System.out.println(e.getMessage());
        }

        return bookings;
    }


    // ==============================
    // UPDATE BOOKING
    // ==============================
    public boolean updateBooking(Booking booking) {

        String sql = """
                UPDATE booking
                SET vehicle_id = ?,
                    driver_id = ?,
                    start_date = ?,
                    end_date = ?,
                    purpose = ?,
                    status = ?
                WHERE booking_id = ?
                """;

        try (Connection connection = Database.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, booking.getVehicleId());
            statement.setInt(2, booking.getDriverId());
            statement.setString(3, booking.getStartDate());
            statement.setString(4, booking.getEndDate());
            statement.setString(5, booking.getPurpose());
            statement.setString(6, booking.getStatus());
            statement.setInt(7, booking.getBookingId());

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {

            System.out.println("Error updating booking:");
            System.out.println(e.getMessage());

            return false;
        }
    }


    // ==============================
    // DELETE BOOKING
    // ==============================
    public boolean deleteBooking(int bookingId) {

        String sql = """
                DELETE FROM booking
                WHERE booking_id = ?
                """;

        try (Connection connection = Database.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, bookingId);

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {

            System.out.println("Error deleting booking:");
            System.out.println(e.getMessage());

            return false;
        }
    }


    // ==============================
    // CREATE BOOKING FROM DATABASE
    // ==============================
    private Booking createBookingFromResult(ResultSet result)
            throws SQLException {

        int bookingId =
                result.getInt("booking_id");

        int vehicleId =
                result.getInt("vehicle_id");

        int driverId =
                result.getInt("driver_id");

        String startDate =
                result.getString("start_date");

        String endDate =
                result.getString("end_date");

        String purpose =
                result.getString("purpose");

        String status =
                result.getString("status");

        return new Booking(
                bookingId,
                vehicleId,
                driverId,
                startDate,
                endDate,
                purpose,
                status
        );
    }public boolean updateBookingStatus(int bookingId, String status) {

    String sql = """
            UPDATE booking
            SET status = ?
            WHERE booking_id = ?
            """;

    try (Connection connection = Database.getConnection();
         PreparedStatement statement = connection.prepareStatement(sql)) {

        statement.setString(1, status);
        statement.setInt(2, bookingId);

        return statement.executeUpdate() > 0;

    } catch (SQLException e) {

        System.out.println("Error updating booking status:");
        System.out.println(e.getMessage());

        return false;
    }
}
}