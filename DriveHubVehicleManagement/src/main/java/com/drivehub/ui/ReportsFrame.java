package com.drivehub.ui;

import com.drivehub.model.Booking;
import com.drivehub.model.Driver;
import com.drivehub.model.MaintenanceRecord;
import com.drivehub.model.Vehicle;
import com.drivehub.service.FleetManager;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class ReportsFrame extends JFrame {

    private final FleetManager fleetManager;

    private JLabel totalVehiclesLabel;
    private JLabel availableVehiclesLabel;
    private JLabel maintenanceVehiclesLabel;

    private JLabel totalDriversLabel;
    private JLabel availableDriversLabel;

    private JLabel totalBookingsLabel;
    private JLabel pendingBookingsLabel;
    private JLabel completedBookingsLabel;

    private JLabel maintenanceRecordsLabel;
    private JLabel maintenanceCostLabel;

    private JTable reportTable;
    private DefaultTableModel tableModel;

    public ReportsFrame(FleetManager fleetManager) {

        this.fleetManager = fleetManager;

        setTitle("DriveHub - Reports");
        setSize(1200, 750);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        buildInterface();
        loadReport();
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

        JPanel titlePanel =
                new JPanel();

        titlePanel.setLayout(
                new BoxLayout(
                        titlePanel,
                        BoxLayout.Y_AXIS
                )
        );

        titlePanel.setOpaque(false);

        JLabel titleLabel =
                new JLabel("DriveHub Reports");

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
                        "Fleet performance and management summary"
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
        // STATISTICS
        // =====================================================

        JPanel statisticsPanel =
                new JPanel(
                        new GridLayout(
                                2, 5, 12, 12
                        )
                );

        statisticsPanel.setOpaque(false);

        totalVehiclesLabel =
                new JLabel("0");

        availableVehiclesLabel =
                new JLabel("0");

        maintenanceVehiclesLabel =
                new JLabel("0");

        totalDriversLabel =
                new JLabel("0");

        availableDriversLabel =
                new JLabel("0");

        totalBookingsLabel =
                new JLabel("0");

        pendingBookingsLabel =
                new JLabel("0");

        completedBookingsLabel =
                new JLabel("0");

        maintenanceRecordsLabel =
                new JLabel("0");

        maintenanceCostLabel =
                new JLabel("0.00");

        statisticsPanel.add(
                createStatCard(
                        "Total Vehicles",
                        totalVehiclesLabel
                )
        );

        statisticsPanel.add(
                createStatCard(
                        "Available Vehicles",
                        availableVehiclesLabel
                )
        );

        statisticsPanel.add(
                createStatCard(
                        "Vehicles in Maintenance",
                        maintenanceVehiclesLabel
                )
        );

        statisticsPanel.add(
                createStatCard(
                        "Total Drivers",
                        totalDriversLabel
                )
        );

        statisticsPanel.add(
                createStatCard(
                        "Available Drivers",
                        availableDriversLabel
                )
        );

        statisticsPanel.add(
                createStatCard(
                        "Total Bookings",
                        totalBookingsLabel
                )
        );

        statisticsPanel.add(
                createStatCard(
                        "Pending Bookings",
                        pendingBookingsLabel
                )
        );

        statisticsPanel.add(
                createStatCard(
                        "Completed Bookings",
                        completedBookingsLabel
                )
        );

        statisticsPanel.add(
                createStatCard(
                        "Maintenance Records",
                        maintenanceRecordsLabel
                )
        );

        statisticsPanel.add(
                createStatCard(
                        "Maintenance Cost",
                        maintenanceCostLabel
                )
        );

        // =====================================================
        // REPORT TABLE
        // =====================================================

        JPanel reportPanel =
                new JPanel(
                        new BorderLayout(10, 10)
                );

        reportPanel.setBackground(Color.WHITE);

        reportPanel.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(220, 225, 232)
                        ),
                        new EmptyBorder(
                                15, 15, 15, 15
                        )
                )
        );

        JLabel reportTitle =
                new JLabel("Vehicle Status Report");

        reportTitle.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        18
                )
        );

        reportTitle.setForeground(
                new Color(25, 35, 55)
        );

        reportPanel.add(
                reportTitle,
                BorderLayout.NORTH
        );

        tableModel =
                new DefaultTableModel(
                        new Object[]{
                            "Vehicle ID",
                            "Plate Number",
                            "Vehicle",
                            "Type",
                            "Year",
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

        reportTable =
                new JTable(tableModel);

        reportTable.setRowHeight(32);

        reportTable.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        13
                )
        );

        reportTable.getTableHeader()
                .setFont(
                        new Font(
                                "Segoe UI",
                                Font.BOLD,
                                13
                        )
                );

        reportTable.getTableHeader()
                .setBackground(
                        new Color(35, 50, 75)
                );

        reportTable.getTableHeader()
                .setForeground(Color.WHITE);

        JScrollPane scrollPane =
                new JScrollPane(reportTable);

        reportPanel.add(
                scrollPane,
                BorderLayout.CENTER
        );

        // =====================================================
        // BUTTONS
        // =====================================================

        JPanel bottomPanel =
                new JPanel(
                        new FlowLayout(
                                FlowLayout.RIGHT
                        )
                );

        bottomPanel.setOpaque(false);

        JButton refreshButton =
                createButton(
                        "Refresh Report",
                        new Color(45, 75, 125)
                );

        JButton summaryButton =
                createButton(
                        "Show Summary",
                        new Color(30, 120, 85)
                );

        JButton closeBottomButton =
                createButton(
                        "Close",
                        new Color(90, 100, 115)
                );

        bottomPanel.add(refreshButton);
        bottomPanel.add(summaryButton);
        bottomPanel.add(closeBottomButton);

        refreshButton.addActionListener(
                e -> loadReport()
        );

        summaryButton.addActionListener(
                e -> showSummary()
        );

        closeBottomButton.addActionListener(
                e -> dispose()
        );

        // =====================================================
        // MAIN CENTER
        // =====================================================

        JPanel centerPanel =
                new JPanel(new BorderLayout(15, 15));

        centerPanel.setOpaque(false);

        centerPanel.add(
                statisticsPanel,
                BorderLayout.NORTH
        );

        centerPanel.add(
                reportPanel,
                BorderLayout.CENTER
        );

        mainPanel.add(
                centerPanel,
                BorderLayout.CENTER
        );

        mainPanel.add(
                bottomPanel,
                BorderLayout.SOUTH
        );

        setContentPane(mainPanel);
    }

    // =========================================================
    // LOAD REPORT
    // =========================================================

    private void loadReport() {

        int totalVehicles =
                fleetManager.getVehicleCount();

        int availableVehicles =
                fleetManager.countVehiclesByStatus(
                        "Available"
                );

        int maintenanceVehicles =
                fleetManager.countVehiclesByStatus(
                        "Maintenance"
                );

        int totalDrivers =
                fleetManager.getDriverCount();

        int availableDrivers =
                fleetManager.countDriversByStatus(
                        "Available"
                );

        int totalBookings =
                fleetManager.getBookingCount();

        int pendingBookings =
                fleetManager.countBookingsByStatus(
                        "Pending"
                );

        int completedBookings =
                fleetManager.countBookingsByStatus(
                        "Completed"
                );

        int maintenanceRecords =
                fleetManager.getMaintenanceCount();

        double maintenanceCost =
                fleetManager.getTotalMaintenanceCost();

        totalVehiclesLabel.setText(
                String.valueOf(totalVehicles)
        );

        availableVehiclesLabel.setText(
                String.valueOf(availableVehicles)
        );

        maintenanceVehiclesLabel.setText(
                String.valueOf(maintenanceVehicles)
        );

        totalDriversLabel.setText(
                String.valueOf(totalDrivers)
        );

        availableDriversLabel.setText(
                String.valueOf(availableDrivers)
        );

        totalBookingsLabel.setText(
                String.valueOf(totalBookings)
        );

        pendingBookingsLabel.setText(
                String.valueOf(pendingBookings)
        );

        completedBookingsLabel.setText(
                String.valueOf(completedBookings)
        );

        maintenanceRecordsLabel.setText(
                String.valueOf(maintenanceRecords)
        );

        maintenanceCostLabel.setText(
                String.format(
                        "%.2f",
                        maintenanceCost
                )
        );

        loadVehicleReport();
    }

    // =========================================================
    // VEHICLE REPORT
    // =========================================================

    private void loadVehicleReport() {

        tableModel.setRowCount(0);

        List<Vehicle> vehicles =
                fleetManager.getVehicles();

        for (Vehicle vehicle : vehicles) {

            tableModel.addRow(
                    new Object[]{
                        vehicle.getVehicleId(),
                        vehicle.getPlateNumber(),
                        vehicle.getMake()
                                + " "
                                + vehicle.getModel(),
                        vehicle.getVehicleType(),
                        vehicle.getYear(),
                        vehicle.getStatus()
                    }
            );
        }
    }

    // =========================================================
    // SUMMARY
    // =========================================================

    private void showSummary() {

        int vehicles =
                fleetManager.getVehicleCount();

        int drivers =
                fleetManager.getDriverCount();

        int bookings =
                fleetManager.getBookingCount();

        int maintenance =
                fleetManager.getMaintenanceCount();

        int pending =
                fleetManager.countBookingsByStatus(
                        "Pending"
                );

        double cost =
                fleetManager.getTotalMaintenanceCost();

        String summary =
                "DRIVEHUB SYSTEM SUMMARY\n"
                + "========================\n\n"
                + "Total Vehicles: "
                + vehicles
                + "\n"
                + "Total Drivers: "
                + drivers
                + "\n"
                + "Total Bookings: "
                + bookings
                + "\n"
                + "Pending Bookings: "
                + pending
                + "\n"
                + "Maintenance Records: "
                + maintenance
                + "\n"
                + String.format(
                        "Total Maintenance Cost: %.2f",
                        cost
                );

        JTextArea textArea =
                new JTextArea(summary);

        textArea.setFont(
                new Font(
                        "Monospaced",
                        Font.PLAIN,
                        14
                )
        );

        textArea.setEditable(false);

        textArea.setBorder(
                new EmptyBorder(
                        15, 15, 15, 15
                )
        );

        JOptionPane.showMessageDialog(
                this,
                textArea,
                "DriveHub Summary",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    // =========================================================
    // STAT CARD
    // =========================================================

    private JPanel createStatCard(
            String title,
            JLabel valueLabel
    ) {

        JPanel card =
                new JPanel();

        card.setLayout(
                new BoxLayout(
                        card,
                        BoxLayout.Y_AXIS
                )
        );

        card.setBackground(Color.WHITE);

        card.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(220, 225, 232)
                        ),
                        new EmptyBorder(
                                12, 15, 12, 15
                        )
                )
        );

        JLabel titleLabel =
                new JLabel(title);

        titleLabel.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        12
                )
        );

        titleLabel.setForeground(
                new Color(100, 110, 125)
        );

        valueLabel.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        23
                )
        );

        valueLabel.setForeground(
                new Color(35, 75, 125)
        );

        card.add(titleLabel);

        card.add(
                Box.createVerticalStrut(5)
        );

        card.add(valueLabel);

        return card;
    }

    // =========================================================
    // BUTTON
    // =========================================================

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
}