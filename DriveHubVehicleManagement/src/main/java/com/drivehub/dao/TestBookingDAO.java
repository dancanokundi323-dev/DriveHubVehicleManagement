package com.drivehub.dao;

import com.drivehub.model.Booking;

import java.util.List;

public class TestBookingDAO {

    public static void main(String[] args) {

        BookingDAO bookingDAO = new BookingDAO();

        System.out.println("======================================");
        System.out.println("       DRIVEHUB BOOKING DAO TEST");
        System.out.println("======================================");


        // ==============================
        // CREATE BOOKINGS
        // ==============================

        Booking booking1 = new Booking(
                0,
                1,
                1,
                "2026-09-30",
                "2026-10-02",
                "Business trip",
                "Pending"
        );

        Booking booking2 = new Booking(
                0,
                2,
                2,
                "2026-10-03",
                "2026-10-05",
                "Delivery",
                "Approved"
        );

        Booking booking3 = new Booking(
                0,
                3,
                3,
                "2026-10-06",
                "2026-10-07",
                "Customer delivery",
                "Pending"
        );


        // ==============================
        // ADD BOOKINGS
        // ==============================

        System.out.println("\nAdding bookings...");

        System.out.println(
                "Booking 1 added: "
                + bookingDAO.addBooking(booking1)
        );

        System.out.println(
                "Booking 2 added: "
                + bookingDAO.addBooking(booking2)
        );

        System.out.println(
                "Booking 3 added: "
                + bookingDAO.addBooking(booking3)
        );


        // ==============================
        // DISPLAY ALL BOOKINGS
        // ==============================

        System.out.println("\nAll bookings:");

        List<Booking> bookings =
                bookingDAO.getAllBookings();

        for (Booking booking : bookings) {

            System.out.println(
                    booking.getBookingId()
                    + " | Vehicle: "
                    + booking.getVehicleId()
                    + " | Driver: "
                    + booking.getDriverId()
                    + " | "
                    + booking.getStartDate()
                    + " to "
                    + booking.getEndDate()
                    + " | "
                    + booking.getPurpose()
                    + " | "
                    + booking.getStatus()
            );
        }


        // ==============================
        // SEARCH BOOKINGS
        // ==============================

        System.out.println("\nSearching for Delivery:");

        List<Booking> searchResults =
                bookingDAO.searchBookings("Delivery");

        for (Booking booking : searchResults) {

            System.out.println(
                    booking.getBookingId()
                    + " | "
                    + booking.getPurpose()
                    + " | "
                    + booking.getStatus()
            );
        }


        // ==============================
        // FIND BOOKING BY ID
        // ==============================

        System.out.println("\nFinding booking with ID 1:");

        Booking foundBooking =
                bookingDAO.getBookingById(1);

        if (foundBooking != null) {

            System.out.println(
                    "Found booking: "
                    + foundBooking.getBookingId()
                    + " | "
                    + foundBooking.getPurpose()
            );

        } else {

            System.out.println("Booking not found.");
        }


        // ==============================
        // BOOKINGS FOR VEHICLE
        // ==============================

        System.out.println("\nBookings for vehicle ID 1:");

        List<Booking> vehicleBookings =
                bookingDAO.getBookingsByVehicle(1);

        for (Booking booking : vehicleBookings) {

            System.out.println(
                    "Booking "
                    + booking.getBookingId()
                    + " | "
                    + booking.getPurpose()
            );
        }


        // ==============================
        // BOOKINGS FOR DRIVER
        // ==============================

        System.out.println("\nBookings for driver ID 1:");

        List<Booking> driverBookings =
                bookingDAO.getBookingsByDriver(1);

        for (Booking booking : driverBookings) {

            System.out.println(
                    "Booking "
                    + booking.getBookingId()
                    + " | "
                    + booking.getPurpose()
            );
        }


        System.out.println("\n======================================");
        System.out.println("Booking DAO test completed.");
        System.out.println("======================================");
    }
}