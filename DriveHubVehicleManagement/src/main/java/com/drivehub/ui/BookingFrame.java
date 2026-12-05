package com.drivehub.ui;

import com.drivehub.model.Booking;
import com.drivehub.model.Driver;
import com.drivehub.model.Vehicle;
import com.drivehub.service.FleetManager;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class BookingFrame extends JFrame {

    private final FleetManager fleetManager;

    private JComboBox<Vehicle> vehicleCombo;
    private JComboBox<Driver> driverCombo;

    private JTextField startDateField;
    private JTextField endDateField;
    private JTextField purposeField;

    private JComboBox<String> statusCombo;
    private JTextField searchField;

    private JTable bookingTable;
    private DefaultTableModel tableModel;

    private int selectedBookingId = -1;

    public BookingFrame(FleetManager fleetManager) {

        this.fleetManager = fleetManager;

        setTitle("DriveHub - Booking Management");
        setSize(1200, 720);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        buildInterface();

        loadVehicles();
        loadDrivers();
        loadBookings();
    }

    private void buildInterface() {

        JPanel mainPanel =
                new JPanel(new BorderLayout(15, 15));

        mainPanel.setBackground(
                new Color(245, 247, 250)
        );

        mainPanel.setBorder(
                new EmptyBorder(20, 20, 20, 20)
        );

        // =====================================================
        // HEADER
        // =====================================================

        JPanel headerPanel =
                new JPanel(new BorderLayout());

        headerPanel.setOpaque(false);

        JLabel titleLabel =
                new JLabel("Booking Management");

        titleLabel.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        28
                )
        );

        titleLabel.setForeground(
                new Color(25, 35, 55)
        );

        JLabel subtitleLabel =
                new JLabel(
                        "Manage vehicle reservations and driver assignments"
                );

        subtitleLabel.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        14
                )
        );

        subtitleLabel.setForeground(
                new Color(100, 110, 125)
        );

        JPanel titlePanel =
                new JPanel();

        titlePanel.setLayout(
                new BoxLayout(
                        titlePanel,
                        BoxLayout.Y_AXIS
                )
        );

        titlePanel.setOpaque(false);

        titlePanel.add(titleLabel);
        titlePanel.add(
                Box.createVerticalStrut(5)
        );
        titlePanel.add(subtitleLabel);

        headerPanel.add(
                titlePanel,
                BorderLayout.WEST
        );

        JButton closeButton =
                createButton(
                        "Close",
                        new Color(90, 100, 115)
                );

        closeButton.addActionListener(
                e -> dispose()
        );

        headerPanel.add(
                closeButton,
                BorderLayout.EAST
        );

        mainPanel.add(
                headerPanel,
                BorderLayout.NORTH
        );

        // =====================================================
        // FORM PANEL
        // =====================================================

        JPanel formPanel =
                new JPanel();

        formPanel.setLayout(
                new BoxLayout(
                        formPanel,
                        BoxLayout.Y_AXIS
                )
        );

        formPanel.setBackground(Color.WHITE);

        formPanel.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(220, 225, 232)
                        ),
                        new EmptyBorder(
                                20, 20, 20, 20
                        )
                )
        );

        JLabel formTitle =
                new JLabel("Booking Details");

        formTitle.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        19
                )
        );

        formTitle.setForeground(
                new Color(25, 35, 55)
        );

        formPanel.add(formTitle);

        formPanel.add(
                Box.createVerticalStrut(18)
        );

        // Vehicle
        formPanel.add(
                createLabel("Vehicle")
        );

        vehicleCombo =
                new JComboBox<>();

        styleComboBox(vehicleCombo);

        formPanel.add(vehicleCombo);

        formPanel.add(
                Box.createVerticalStrut(14)
        );

        // Driver
        formPanel.add(
                createLabel("Driver")
        );

        driverCombo =
                new JComboBox<>();

        styleComboBox(driverCombo);

        formPanel.add(driverCombo);

        formPanel.add(
                Box.createVerticalStrut(14)
        );

        // Start Date
        formPanel.add(
                createLabel(
                        "Start Date (YYYY-MM-DD)"
                )
        );

        startDateField =
                new JTextField();

        styleTextField(startDateField);

        formPanel.add(startDateField);

        formPanel.add(
                Box.createVerticalStrut(14)
        );

        // End Date
        formPanel.add(
                createLabel(
                        "End Date (YYYY-MM-DD)"
                )
        );

        endDateField =
                new JTextField();

        styleTextField(endDateField);

        formPanel.add(endDateField);

        formPanel.add(
                Box.createVerticalStrut(14)
        );

        // Purpose
        formPanel.add(
                createLabel("Purpose")
        );

        purposeField =
                new JTextField();

        styleTextField(purposeField);

        formPanel.add(purposeField);

        formPanel.add(
                Box.createVerticalStrut(14)
        );

        // Status
        formPanel.add(
                createLabel("Status")
        );

        statusCombo =
                new JComboBox<>(
                        new String[]{
                            "Pending",
                            "Approved",
                            "Completed",
                            "Cancelled"
                        }
                );

        styleComboBox(statusCombo);

        formPanel.add(statusCombo);

        formPanel.add(
                Box.createVerticalStrut(20)
        );

        // =====================================================
        // BUTTONS
        // =====================================================

        JPanel buttonPanel =
                new JPanel(
                        new GridLayout(
                                2, 2, 8, 8
                        )
                );

        buttonPanel.setOpaque(false);

        JButton addButton =
                createButton(
                        "Add Booking",
                        new Color(30, 120, 85)
                );

        JButton updateButton =
                createButton(
                        "Update",
                        new Color(35, 90, 150)
                );

        JButton deleteButton =
                createButton(
                        "Delete",
                        new Color(180, 55, 55)
                );

        JButton clearButton =
                createButton(
                        "Clear",
                        new Color(90, 100, 115)
                );

        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(clearButton);

        formPanel.add(buttonPanel);

        // Actions
        addButton.addActionListener(
                e -> addBooking()
        );

        updateButton.addActionListener(
                e -> updateBooking()
        );

        deleteButton.addActionListener(
                e -> deleteBooking()
        );

        clearButton.addActionListener(
                e -> clearForm()
        );

        // =====================================================
        // TABLE PANEL
        // =====================================================

        JPanel tablePanel =
                new JPanel(
                        new BorderLayout(10, 10)
                );

        tablePanel.setBackground(Color.WHITE);

        tablePanel.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(220, 225, 232)
                        ),
                        new EmptyBorder(
                                15, 15, 15, 15
                        )
                )
        );

        // Search
        JPanel searchPanel =
                new JPanel(
                        new BorderLayout(
                                10, 0
                        )
                );

        searchPanel.setOpaque(false);

        JLabel searchLabel =
                new JLabel("Search:");

        searchLabel.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        14
                )
        );

        searchField =
                new JTextField();

        styleTextField(searchField);

        JButton searchButton =
                createButton(
                        "Search",
                        new Color(45, 75, 125)
                );

        JButton refreshButton =
                createButton(
                        "Refresh",
                        new Color(90, 100, 115)
                );

        JButton processButton =
                createButton(
                        "Process Next",
                        new Color(130, 85, 35)
                );

        JPanel searchButtons =
                new JPanel(
                        new FlowLayout(
                                FlowLayout.RIGHT,
                                7,
                                0
                        )
                );

        searchButtons.setOpaque(false);

        searchButtons.add(searchButton);
        searchButtons.add(refreshButton);
        searchButtons.add(processButton);

        searchPanel.add(
                searchLabel,
                BorderLayout.WEST
        );

        searchPanel.add(
                searchField,
                BorderLayout.CENTER
        );

        searchPanel.add(
                searchButtons,
                BorderLayout.EAST
        );

        tablePanel.add(
                searchPanel,
                BorderLayout.NORTH
        );

        // =====================================================
        // TABLE
        // =====================================================

        tableModel =
                new DefaultTableModel(
                        new Object[]{
                            "ID",
                            "Vehicle",
                            "Driver",
                            "Start Date",
                            "End Date",
                            "Purpose",
                            "Status"
                        },
                        0
                ) {

                    @Override
                    public boolean isCellEditable(
                            int row,
                            int column
                    ) {
                        return false;
                    }
                };

        bookingTable =
                new JTable(tableModel);

        bookingTable.setRowHeight(32);

        bookingTable.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        13
                )
        );

        bookingTable.getTableHeader()
                .setFont(
                        new Font(
                                "Segoe UI",
                                Font.BOLD,
                                13
                        )
                );

        bookingTable.getTableHeader()
                .setBackground(
                        new Color(35, 50, 75)
                );

        bookingTable.getTableHeader()
                .setForeground(Color.WHITE);

        bookingTable.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        bookingTable.setGridColor(
                new Color(225, 228, 233)
        );

        JScrollPane scrollPane =
                new JScrollPane(
                        bookingTable
                );

        tablePanel.add(
                scrollPane,
                BorderLayout.CENTER
        );

        // =====================================================
        // SEARCH ACTIONS
        // =====================================================

        searchButton.addActionListener(
                e -> searchBookings()
        );

        refreshButton.addActionListener(
                e -> {
                    loadVehicles();
                    loadDrivers();
                    loadBookings();
                }
        );

        searchField.addActionListener(
                e -> searchBookings()
        );

        // =====================================================
        // PROCESS QUEUE BUTTON
        // =====================================================

        processButton.addActionListener(
                e -> processNextBooking()
        );

        // =====================================================
        // TABLE SELECTION
        // =====================================================

        bookingTable.getSelectionModel()
                .addListSelectionListener(e -> {

                    if (!e.getValueIsAdjusting()) {
                        selectBooking();
                    }

                });

        // =====================================================
        // ADD PANELS
        // =====================================================

        formPanel.setPreferredSize(
                new Dimension(350, 500)
        );

        mainPanel.add(
                formPanel,
                BorderLayout.WEST
        );

        mainPanel.add(
                tablePanel,
                BorderLayout.CENTER
        );

        setContentPane(mainPanel);
    }

    // =========================================================
    // LOAD VEHICLES
    // =========================================================

    private void loadVehicles() {

        vehicleCombo.removeAllItems();

        List<Vehicle> vehicles =
                fleetManager.getVehicles();

        for (Vehicle vehicle : vehicles) {

            vehicleCombo.addItem(vehicle);
        }
    }

    // =========================================================
    // LOAD DRIVERS
    // =========================================================

    private void loadDrivers() {

        driverCombo.removeAllItems();

        List<Driver> drivers =
                fleetManager.getDrivers();

        for (Driver driver : drivers) {

            driverCombo.addItem(driver);
        }
    }

    // =========================================================
    // ADD BOOKING
    // =========================================================

    private void addBooking() {

        if (!validateForm()) {
            return;
        }

        Vehicle vehicle =
                (Vehicle) vehicleCombo.getSelectedItem();

        Driver driver =
                (Driver) driverCombo.getSelectedItem();

        Booking booking =
                new Booking();

        booking.setVehicleId(
                vehicle.getVehicleId()
        );

        booking.setDriverId(
                driver.getDriverId()
        );

        booking.setStartDate(
                startDateField.getText().trim()
        );

        booking.setEndDate(
                endDateField.getText().trim()
        );

        booking.setPurpose(
                purposeField.getText().trim()
        );

        booking.setStatus(
                statusCombo.getSelectedItem()
                        .toString()
        );

        boolean success =
                fleetManager.addBooking(
                        booking
                );

        if (success) {

            JOptionPane.showMessageDialog(
                    this,
                    "Booking added successfully!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
            );

            clearForm();
            loadBookings();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Failed to add booking.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // =========================================================
    // UPDATE BOOKING
    // =========================================================

    private void updateBooking() {

        if (selectedBookingId == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select a booking first.",
                    "No Booking Selected",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        if (!validateForm()) {
            return;
        }

        Vehicle vehicle =
                (Vehicle) vehicleCombo.getSelectedItem();

        Driver driver =
                (Driver) driverCombo.getSelectedItem();

        Booking booking =
                new Booking();

        booking.setBookingId(
                selectedBookingId
        );

        booking.setVehicleId(
                vehicle.getVehicleId()
        );

        booking.setDriverId(
                driver.getDriverId()
        );

        booking.setStartDate(
                startDateField.getText().trim()
        );

        booking.setEndDate(
                endDateField.getText().trim()
        );

        booking.setPurpose(
                purposeField.getText().trim()
        );

        booking.setStatus(
                statusCombo.getSelectedItem()
                        .toString()
        );

        boolean success =
                fleetManager.updateBooking(
                        booking
                );

        if (success) {

            JOptionPane.showMessageDialog(
                    this,
                    "Booking updated successfully!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
            );

            clearForm();
            loadBookings();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Failed to update booking.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // =========================================================
    // DELETE BOOKING
    // =========================================================

    private void deleteBooking() {

        if (selectedBookingId == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select a booking first.",
                    "No Booking Selected",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        int answer =
                JOptionPane.showConfirmDialog(
                        this,
                        "Are you sure you want to delete this booking?",
                        "Confirm Delete",
                        JOptionPane.YES_NO_OPTION,
                        JOptionPane.WARNING_MESSAGE
                );

        if (answer != JOptionPane.YES_OPTION) {
            return;
        }

        boolean success =
                fleetManager.deleteBooking(
                        selectedBookingId
                );

        if (success) {

            JOptionPane.showMessageDialog(
                    this,
                    "Booking deleted successfully!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
            );

            clearForm();
            loadBookings();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Failed to delete booking.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // =========================================================
    // LOAD BOOKINGS
    // =========================================================

    private void loadBookings() {

        List<Booking> bookings =
                fleetManager.getBookings();

        displayBookings(bookings);
    }

    // =========================================================
    // DISPLAY BOOKINGS
    // =========================================================

    private void displayBookings(
            List<Booking> bookings
    ) {

        tableModel.setRowCount(0);

        for (Booking booking : bookings) {

            Vehicle vehicle =
                    fleetManager.findVehicleById(
                            booking.getVehicleId()
                    );

            Driver driver =
                    fleetManager.findDriverById(
                            booking.getDriverId()
                    );

            String vehicleText =
                    vehicle != null
                    ? vehicle.toString()
                    : "Vehicle #" +
                      booking.getVehicleId();

            String driverText =
                    driver != null
                    ? driver.getFullName()
                    : "Driver #" +
                      booking.getDriverId();

            tableModel.addRow(
                    new Object[]{
                        booking.getBookingId(),
                        vehicleText,
                        driverText,
                        booking.getStartDate(),
                        booking.getEndDate(),
                        booking.getPurpose(),
                        booking.getStatus()
                    }
            );
        }
    }

    // =========================================================
    // SEARCH
    // =========================================================

    private void searchBookings() {

        String keyword =
                searchField.getText().trim();

        if (keyword.isEmpty()) {

            loadBookings();
            return;
        }

        List<Booking> bookings =
                fleetManager.searchBookings(
                        keyword
                );

        displayBookings(bookings);
    }

    // =========================================================
    // SELECT BOOKING
    // =========================================================

    private void selectBooking() {

        int selectedRow =
                bookingTable.getSelectedRow();

        if (selectedRow == -1) {
            return;
        }

        selectedBookingId =
                Integer.parseInt(
                        tableModel.getValueAt(
                                selectedRow,
                                0
                        ).toString()
                );

        Booking booking =
                fleetManager.findBookingById(
                        selectedBookingId
                );

        if (booking == null) {
            return;
        }

        selectVehicle(
                booking.getVehicleId()
        );

        selectDriver(
                booking.getDriverId()
        );

        startDateField.setText(
                booking.getStartDate()
        );

        endDateField.setText(
                booking.getEndDate()
        );

        purposeField.setText(
                booking.getPurpose()
        );

        statusCombo.setSelectedItem(
                booking.getStatus()
        );
    }

    // =========================================================
    // SELECT VEHICLE
    // =========================================================

    private void selectVehicle(int vehicleId) {

        for (int i = 0;
             i < vehicleCombo.getItemCount();
             i++) {

            Vehicle vehicle =
                    vehicleCombo.getItemAt(i);

            if (vehicle.getVehicleId()
                    == vehicleId) {

                vehicleCombo.setSelectedIndex(i);
                break;
            }
        }
    }

    // =========================================================
    // SELECT DRIVER
    // =========================================================

    private void selectDriver(int driverId) {

        for (int i = 0;
             i < driverCombo.getItemCount();
             i++) {

            Driver driver =
                    driverCombo.getItemAt(i);

            if (driver.getDriverId()
                    == driverId) {

                driverCombo.setSelectedIndex(i);
                break;
            }
        }
    }

    // =========================================================
    // PROCESS QUEUE
    // =========================================================

    private void processNextBooking() {

        Booking next =
                fleetManager.getNextPendingBooking();

        if (next == null) {

            JOptionPane.showMessageDialog(
                    this,
                    "There are no pending bookings in the queue.",
                    "Booking Queue",
                    JOptionPane.INFORMATION_MESSAGE
            );

            return;
        }

        Booking processed =
                fleetManager.processNextBooking();

        if (processed != null) {

            JOptionPane.showMessageDialog(
                    this,
                    "Processed Booking #"
                    + processed.getBookingId()
                    + "\n\nThe booking has been removed "
                    + "from the pending queue.",
                    "Queue Processing",
                    JOptionPane.INFORMATION_MESSAGE
            );

            loadBookings();
        }
    }

    // =========================================================
    // CLEAR FORM
    // =========================================================

    private void clearForm() {

        selectedBookingId = -1;

        if (vehicleCombo.getItemCount() > 0) {
            vehicleCombo.setSelectedIndex(0);
        }

        if (driverCombo.getItemCount() > 0) {
            driverCombo.setSelectedIndex(0);
        }

        startDateField.setText("");
        endDateField.setText("");
        purposeField.setText("");

        statusCombo.setSelectedIndex(0);

        bookingTable.clearSelection();
    }

    // =========================================================
    // VALIDATION
    // =========================================================

   private boolean validateForm() {

    // Check vehicle
    if (vehicleCombo.getSelectedItem() == null) {

        JOptionPane.showMessageDialog(
                this,
                "Please add a vehicle first.",
                "Validation Error",
                JOptionPane.WARNING_MESSAGE
        );

        vehicleCombo.requestFocus();
        return false;
    }

    // Check driver
    if (driverCombo.getSelectedItem() == null) {

        JOptionPane.showMessageDialog(
                this,
                "Please add a driver first.",
                "Validation Error",
                JOptionPane.WARNING_MESSAGE
        );

        driverCombo.requestFocus();
        return false;
    }

    String startDate =
            startDateField.getText().trim();

    String endDate =
            endDateField.getText().trim();

    // Check start date
    if (startDate.isEmpty()) {

        JOptionPane.showMessageDialog(
                this,
                "Please enter the start date.",
                "Validation Error",
                JOptionPane.WARNING_MESSAGE
        );

        startDateField.requestFocus();
        return false;
    }

    // Check end date
    if (endDate.isEmpty()) {

        JOptionPane.showMessageDialog(
                this,
                "Please enter the end date.",
                "Validation Error",
                JOptionPane.WARNING_MESSAGE
        );

        endDateField.requestFocus();
        return false;
    }

    // Validate date format
    java.time.LocalDate start;
    java.time.LocalDate end;

    try {

        start = java.time.LocalDate.parse(startDate);
        end = java.time.LocalDate.parse(endDate);

    } catch (java.time.format.DateTimeParseException e) {

        JOptionPane.showMessageDialog(
                this,
                "Please enter dates in the format:\n"
                + "YYYY-MM-DD\n\n"
                + "Example: 2026-10-05",
                "Invalid Date",
                JOptionPane.WARNING_MESSAGE
        );

        return false;
    }

    // Check that end date is not before start date
    if (end.isBefore(start)) {

        JOptionPane.showMessageDialog(
                this,
                "End date cannot be before the start date.",
                "Invalid Date Range",
                JOptionPane.WARNING_MESSAGE
        );

        endDateField.requestFocus();
        return false;
    }

    return true;
}

    // =========================================================
    // UI HELPERS
    // =========================================================

    private JLabel createLabel(String text) {

        JLabel label =
                new JLabel(text);

        label.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        13
                )
        );

        label.setForeground(
                new Color(65, 75, 90)
        );

        return label;
    }

    private JButton createButton(
            String text,
            Color background
    ) {

        JButton button =
                new JButton(text);

        button.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        12
                )
        );

        button.setForeground(Color.WHITE);
        button.setBackground(background);

        button.setFocusPainted(false);
        button.setBorderPainted(false);

        button.setCursor(
                new Cursor(
                        Cursor.HAND_CURSOR
                )
        );

        return button;
    }

    private void styleTextField(
            JTextField field
    ) {

        field.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        13
                )
        );

        field.setPreferredSize(
                new Dimension(280, 35)
        );

        field.setMaximumSize(
                new Dimension(
                        Integer.MAX_VALUE,
                        35
                )
        );
    }

    private void styleComboBox(
            JComboBox<?> combo
    ) {

        combo.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        13
                )
        );

        combo.setPreferredSize(
                new Dimension(280, 35)
        );

        combo.setMaximumSize(
                new Dimension(
                        Integer.MAX_VALUE,
                        35
                )
        );
    }
}