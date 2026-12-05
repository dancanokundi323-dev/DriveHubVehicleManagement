package com.drivehub.service;

import com.drivehub.dao.BookingDAO;
import com.drivehub.dao.DriverDAO;
import com.drivehub.dao.MaintenanceDAO;
import com.drivehub.dao.VehicleDAO;
import com.drivehub.model.Booking;
import com.drivehub.model.Driver;
import com.drivehub.model.MaintenanceRecord;
import com.drivehub.model.Vehicle;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.List;
import java.util.Queue;

/**
 * FleetManager
 *
 * Business and application logic layer for DriveHub.
 *
 * Responsibilities:
 * - Manage vehicles
 * - Manage drivers
 * - Manage bookings
 * - Manage maintenance
 * - Maintain application data structures
 * - Maintain booking queue
 * - Maintain action history
 * - Provide dashboard statistics
 */
public class FleetManager {

    // =========================================================
    // DAO OBJECTS
    // =========================================================

    private final VehicleDAO vehicleDAO;
    private final DriverDAO driverDAO;
    private final BookingDAO bookingDAO;
    private final MaintenanceDAO maintenanceDAO;


    // =========================================================
    // DATA STRUCTURES
    // =========================================================

    private final ArrayList<Vehicle> vehicleList;

    private final HashMap<Integer, Vehicle> vehicleMap;

    private final Queue<Booking> bookingQueue;

    private final Deque<String> actionStack;


    // =========================================================
    // CONSTRUCTOR
    // =========================================================

    public FleetManager() {

        vehicleDAO = new VehicleDAO();
        driverDAO = new DriverDAO();
        bookingDAO = new BookingDAO();
        maintenanceDAO = new MaintenanceDAO();

        vehicleList = new ArrayList<>();
        vehicleMap = new HashMap<>();

        bookingQueue = new ArrayDeque<>();

        actionStack = new ArrayDeque<>();

        loadVehicles();

        loadPendingBookings();
    }


    // =========================================================
    // VEHICLE MANAGEMENT
    // =========================================================

    public void loadVehicles() {

        vehicleList.clear();
        vehicleMap.clear();

        List<Vehicle> vehicles =
                vehicleDAO.getAllVehicles();

        for (Vehicle vehicle : vehicles) {

            vehicleList.add(vehicle);

            vehicleMap.put(
                    vehicle.getVehicleId(),
                    vehicle
            );
        }

        recordAction(
                "Loaded "
                + vehicles.size()
                + " vehicles from database"
        );
    }


    public List<Vehicle> getVehicles() {

        return new ArrayList<>(vehicleList);
    }


    public Vehicle findVehicleById(int vehicleId) {

        return vehicleMap.get(vehicleId);
    }


    public boolean addVehicle(Vehicle vehicle) {

        boolean success =
                vehicleDAO.addVehicle(vehicle);

        if (success) {

            loadVehicles();

            recordAction(
                    "Added vehicle: "
                    + vehicle.getPlateNumber()
            );
        }

        return success;
    }


    public boolean updateVehicle(Vehicle vehicle) {

        boolean success =
                vehicleDAO.updateVehicle(vehicle);

        if (success) {

            loadVehicles();

            recordAction(
                    "Updated vehicle: "
                    + vehicle.getPlateNumber()
            );
        }

        return success;
    }


    public boolean deleteVehicle(int vehicleId) {

        Vehicle vehicle =
                findVehicleById(vehicleId);

        if (vehicle == null) {

            return false;
        }

        boolean success =
                vehicleDAO.deleteVehicle(vehicleId);

        if (success) {

            loadVehicles();

            recordAction(
                    "Deleted vehicle: "
                    + vehicle.getPlateNumber()
            );
        }

        return success;
    }


    public List<Vehicle> searchVehicles(
            String keyword) {

        return vehicleDAO.searchVehicles(
                keyword
        );
    }


    public boolean updateVehicleStatus(
            int vehicleId,
            String status) {

        Vehicle vehicle =
                findVehicleById(vehicleId);

        if (vehicle == null) {

            return false;
        }

        boolean success =
                vehicleDAO.updateVehicleStatus(
                        vehicleId,
                        status
                );

        if (success) {

            vehicle.setStatus(status);

            loadVehicles();

            recordAction(
                    "Vehicle "
                    + vehicle.getPlateNumber()
                    + " status changed to "
                    + status
            );
        }

        return success;
    }


    // =========================================================
    // DRIVER MANAGEMENT
    // =========================================================

    public Driver findDriverById(int driverId) {

        return driverDAO.getDriverById(
                driverId
        );
    }


    public List<Driver> getDrivers() {

        return driverDAO.getAllDrivers();
    }


    public boolean addDriver(Driver driver) {

        boolean success =
                driverDAO.addDriver(driver);

        if (success) {

            recordAction(
                    "Added driver: "
                    + driver.getFullName()
            );
        }

        return success;
    }


    public boolean updateDriver(Driver driver) {

        boolean success =
                driverDAO.updateDriver(driver);

        if (success) {

            recordAction(
                    "Updated driver: "
                    + driver.getFullName()
            );
        }

        return success;
    }


    public boolean deleteDriver(int driverId) {

        Driver driver =
                findDriverById(driverId);

        if (driver == null) {

            return false;
        }

        boolean success =
                driverDAO.deleteDriver(driverId);

        if (success) {

            recordAction(
                    "Deleted driver: "
                    + driver.getFullName()
            );
        }

        return success;
    }


    public List<Driver> searchDrivers(
            String keyword) {

        return driverDAO.searchDrivers(
                keyword
        );
    }


    /**
     * Count drivers by status.
     *
     * This method is used by the ReportsFrame
     * and TestFleetManager.
     */
    public int countDriversByStatus(
            String status) {

        int count = 0;

        List<Driver> drivers =
                driverDAO.getAllDrivers();

        for (Driver driver : drivers) {

            if (driver.getStatus() != null
                    && driver.getStatus()
                    .equalsIgnoreCase(status)) {

                count++;
            }
        }

        return count;
    }


    // =========================================================
    // BOOKING MANAGEMENT
    // =========================================================

    public boolean addBooking(
            Booking booking) {

        Vehicle vehicle =
                findVehicleById(
                        booking.getVehicleId()
                );

        Driver driver =
                findDriverById(
                        booking.getDriverId()
                );

        if (vehicle == null) {

            System.out.println(
                    "Cannot create booking. "
                    + "Vehicle not found."
            );

            return false;
        }

        if (driver == null) {

            System.out.println(
                    "Cannot create booking. "
                    + "Driver not found."
            );

            return false;
        }

        // Vehicle must be available
        if (!"Available".equalsIgnoreCase(
                vehicle.getStatus())) {

            System.out.println(
                    "Cannot create booking. "
                    + "Vehicle is not available."
            );

            return false;
        }

        boolean success =
                bookingDAO.addBooking(
                        booking
                );

        if (success) {

            // Mark vehicle as Booked
            boolean statusUpdated =
                    vehicleDAO.updateVehicleStatus(
                            vehicle.getVehicleId(),
                            "Booked"
                    );

            if (statusUpdated) {

                vehicle.setStatus("Booked");
            }

            // Add pending booking to queue
            if ("Pending".equalsIgnoreCase(
                    booking.getStatus())) {

                bookingQueue.offer(booking);
            }

            loadVehicles();

            recordAction(
                    "Created booking for vehicle "
                    + vehicle.getPlateNumber()
            );
        }

        return success;
    }


    public List<Booking> getBookings() {

        return bookingDAO.getAllBookings();
    }


    public Booking findBookingById(
            int bookingId) {

        return bookingDAO.getBookingById(
                bookingId
        );
    }


    public List<Booking> searchBookings(
            String keyword) {

        return bookingDAO.searchBookings(
                keyword
        );
    }


    public boolean updateBooking(
            Booking booking) {

        boolean success =
                bookingDAO.updateBooking(
                        booking
                );

        if (success) {

            recordAction(
                    "Updated booking #"
                    + booking.getBookingId()
            );
        }

        return success;
    }


    public boolean deleteBooking(
            int bookingId) {

        Booking booking =
                bookingDAO.getBookingById(
                        bookingId
                );

        if (booking == null) {

            return false;
        }

        boolean success =
                bookingDAO.deleteBooking(
                        bookingId
                );

        if (success) {

            recordAction(
                    "Deleted booking #"
                    + bookingId
            );
        }

        return success;
    }


    // =========================================================
    // BOOKING QUEUE
    // =========================================================

    public void loadPendingBookings() {

        bookingQueue.clear();

        List<Booking> bookings =
                bookingDAO.getAllBookings();

        for (Booking booking : bookings) {

            if ("Pending".equalsIgnoreCase(
                    booking.getStatus())) {

                bookingQueue.offer(booking);
            }
        }
    }


    /**
     * Returns number of pending bookings.
     *
     * Kept as a compatibility method for the
     * existing application and test class.
     */
    public int getPendingBookingCount() {

        return bookingQueue.size();
    }


    /**
     * Returns the next pending booking without
     * removing it from the queue.
     *
     * Kept as a compatibility method for
     * BookingFrame and TestFleetManager.
     */
    public Booking getNextPendingBooking() {

        return bookingQueue.peek();
    }


    /**
     * Alternative queue method.
     */
    public int getPendingBookingQueueSize() {

        return bookingQueue.size();
    }


    /**
     * Alternative queue method.
     */
    public Booking peekNextBooking() {

        return bookingQueue.peek();
    }


    /**
     * Process the next pending booking.
     *
     * Booking:
     * Pending → Completed
     *
     * Vehicle:
     * Booked → Available
     */
    public Booking processNextBooking() {

        Booking booking =
                bookingQueue.peek();

        if (booking == null) {

            return null;
        }

        boolean success =
                bookingDAO.updateBookingStatus(
                        booking.getBookingId(),
                        "Completed"
                );

        if (success) {

            bookingQueue.poll();

            booking.setStatus("Completed");

            boolean vehicleUpdated =
                    vehicleDAO.updateVehicleStatus(
                            booking.getVehicleId(),
                            "Available"
                    );

            if (vehicleUpdated) {

                loadVehicles();
            }

            recordAction(
                    "Completed booking #"
                    + booking.getBookingId()
                    + " and returned vehicle "
                    + "to Available"
            );

            return booking;
        }

        return null;
    }


    // =========================================================
    // MAINTENANCE MANAGEMENT
    // =========================================================

    public boolean addMaintenance(
            MaintenanceRecord maintenance) {

        Vehicle vehicle =
                findVehicleById(
                        maintenance.getVehicleId()
                );

        if (vehicle == null) {

            System.out.println(
                    "Cannot add maintenance. "
                    + "Vehicle not found."
            );

            return false;
        }

        // Prevent maintenance on booked vehicle
        if ("Booked".equalsIgnoreCase(
                vehicle.getStatus())) {

            System.out.println(
                    "Cannot add maintenance. "
                    + "Vehicle is currently booked."
            );

            return false;
        }

        boolean success =
                maintenanceDAO.addMaintenance(
                        maintenance
                );

        if (success) {

            boolean statusUpdated =
                    vehicleDAO.updateVehicleStatus(
                            vehicle.getVehicleId(),
                            "Maintenance"
                    );

            if (statusUpdated) {

                vehicle.setStatus(
                        "Maintenance"
                );

                loadVehicles();
            }

            recordAction(
                    "Added maintenance for "
                    + vehicle.getPlateNumber()
                    + " and marked vehicle as Maintenance"
            );
        }

        return success;
    }


    public List<MaintenanceRecord>
    getMaintenanceRecords() {

        return maintenanceDAO
                .getAllMaintenance();
    }


    public MaintenanceRecord
    findMaintenanceById(
            int maintenanceId) {

        return maintenanceDAO
                .getMaintenanceById(
                        maintenanceId
                );
    }


    public List<MaintenanceRecord>
    searchMaintenance(
            String keyword) {

        return maintenanceDAO
                .searchMaintenance(
                        keyword
                );
    }


    public boolean updateMaintenance(
            MaintenanceRecord maintenance) {

        boolean success =
                maintenanceDAO.updateMaintenance(
                        maintenance
                );

        if (success) {

            recordAction(
                    "Updated maintenance #"
                    + maintenance.getMaintenanceId()
            );
        }

        return success;
    }


    public boolean deleteMaintenance(
            int maintenanceId) {

        MaintenanceRecord maintenance =
                maintenanceDAO.getMaintenanceById(
                        maintenanceId
                );

        if (maintenance == null) {

            return false;
        }

        boolean success =
                maintenanceDAO.deleteMaintenance(
                        maintenanceId
                );

        if (success) {

            recordAction(
                    "Deleted maintenance #"
                    + maintenanceId
            );
        }

        return success;
    }


    /**
     * Complete maintenance.
     *
     * Maintenance:
     * Pending → Completed
     *
     * Vehicle:
     * Maintenance → Available
     */
    public boolean completeMaintenance(
            int maintenanceId) {

        MaintenanceRecord maintenance =
                maintenanceDAO.getMaintenanceById(
                        maintenanceId
                );

        if (maintenance == null) {

            System.out.println(
                    "Maintenance record not found."
            );

            return false;
        }

        boolean maintenanceUpdated =
                maintenanceDAO.updateMaintenanceStatus(
                        maintenanceId,
                        "Completed"
                );

        if (!maintenanceUpdated) {

            return false;
        }

        boolean vehicleUpdated =
                vehicleDAO.updateVehicleStatus(
                        maintenance.getVehicleId(),
                        "Available"
                );

        if (vehicleUpdated) {

            loadVehicles();

            recordAction(
                    "Completed maintenance #"
                    + maintenanceId
                    + " and returned vehicle "
                    + "to Available"
            );

            return true;
        }

        return false;
    }


    public double getTotalMaintenanceCost() {

        return maintenanceDAO
                .getTotalMaintenanceCost();
    }


    public int countMaintenanceByStatus(
            String status) {

        int count = 0;

        List<MaintenanceRecord> records =
                maintenanceDAO.getAllMaintenance();

        for (MaintenanceRecord record : records) {

            if (record.getStatus() != null
                    && record.getStatus()
                    .equalsIgnoreCase(status)) {

                count++;
            }
        }

        return count;
    }


    // =========================================================
    // DASHBOARD STATISTICS
    // =========================================================

    public int getVehicleCount() {

        return vehicleList.size();
    }


    public int getDriverCount() {

        return driverDAO
                .getAllDrivers()
                .size();
    }


    public int getBookingCount() {

        return bookingDAO
                .getAllBookings()
                .size();
    }


    public int getMaintenanceCount() {

        return maintenanceDAO
                .getAllMaintenance()
                .size();
    }


    public int countVehiclesByStatus(
            String status) {

        int count = 0;

        for (Vehicle vehicle : vehicleList) {

            if (vehicle.getStatus() != null
                    && vehicle.getStatus()
                    .equalsIgnoreCase(status)) {

                count++;
            }
        }

        return count;
    }


    public int countBookingsByStatus(
            String status) {

        int count = 0;

        List<Booking> bookings =
                bookingDAO.getAllBookings();

        for (Booking booking : bookings) {

            if (booking.getStatus() != null
                    && booking.getStatus()
                    .equalsIgnoreCase(status)) {

                count++;
            }
        }

        return count;
    }


    // =========================================================
    // ACTION HISTORY
    // =========================================================

    public void recordAction(
            String action) {

        if (action == null
                || action.trim().isEmpty()) {

            return;
        }

        actionStack.push(action);
    }


    public String getLastAction() {

        if (actionStack.isEmpty()) {

            return null;
        }

        return actionStack.peek();
    }


    /**
     * Returns the number of actions in the stack.
     */
    public int getActionHistorySize() {

        return actionStack.size();
    }


    public List<String> getActionHistory() {

        return new ArrayList<>(
                actionStack
        );
    }


    public void clearActionHistory() {

        actionStack.clear();
    }


    // =========================================================
    // REFRESH
    // =========================================================

    public void refresh() {

        loadVehicles();

        loadPendingBookings();
    }


    // =========================================================
    // DAO ACCESS
    // =========================================================

    public VehicleDAO getVehicleDAO() {

        return vehicleDAO;
    }


    public DriverDAO getDriverDAO() {

        return driverDAO;
    }


    public BookingDAO getBookingDAO() {

        return bookingDAO;
    }


    public MaintenanceDAO getMaintenanceDAO() {

        return maintenanceDAO;
    }
}