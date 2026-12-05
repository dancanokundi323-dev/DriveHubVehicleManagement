package com.drivehub.ui;

import com.drivehub.model.MaintenanceRecord;
import com.drivehub.model.Vehicle;
import com.drivehub.service.FleetManager;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class MaintenanceFrame extends JFrame {

    private final FleetManager fleetManager;

    private JComboBox<Vehicle> vehicleCombo;
    private JComboBox<String> serviceTypeCombo;
    private JTextField serviceDateField;
    private JTextField costField;
    private JComboBox<String> statusCombo;
    private JTextArea descriptionArea;

    private JTextField searchField;

    private JTable maintenanceTable;
    private DefaultTableModel tableModel;

    private int selectedMaintenanceId = -1;

    public MaintenanceFrame(FleetManager fleetManager) {

        this.fleetManager = fleetManager;

        setTitle("DriveHub - Maintenance Management");
        setSize(1200, 720);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        buildInterface();

        loadVehicles();
        loadMaintenance();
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
                new JLabel("Maintenance Management");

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
                        "Track vehicle servicing, maintenance costs and service history"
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
                                18, 20, 18, 20
                        )
                )
        );

        JLabel formTitle =
                new JLabel("Maintenance Details");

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
                Box.createVerticalStrut(15)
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
                Box.createVerticalStrut(10)
        );

        // Service Type
        formPanel.add(
                createLabel("Service Type")
        );

        serviceTypeCombo =
                new JComboBox<>(
                        new String[]{
                            "Oil Change",
                            "Brake Service",
                            "Engine Repair",
                            "Tyre Replacement",
                            "Electrical Repair",
                            "General Service",
                            "Body Repair",
                            "Inspection",
                            "Other"
                        }
                );

        styleComboBox(serviceTypeCombo);

        formPanel.add(serviceTypeCombo);

        formPanel.add(
                Box.createVerticalStrut(10)
        );

        // Service Date
        formPanel.add(
                createLabel(
                        "Service Date (YYYY-MM-DD)"
                )
        );

        serviceDateField =
                new JTextField();

        styleTextField(serviceDateField);

        formPanel.add(serviceDateField);

        formPanel.add(
                Box.createVerticalStrut(10)
        );

        // Cost
        formPanel.add(
                createLabel("Maintenance Cost")
        );

        costField =
                new JTextField();

        styleTextField(costField);

        formPanel.add(costField);

        formPanel.add(
                Box.createVerticalStrut(10)
        );

        // Status
        formPanel.add(
                createLabel("Status")
        );

        statusCombo =
                new JComboBox<>(
                        new String[]{
                            "Pending",
                            "In Progress",
                            "Completed",
                            "Cancelled"
                        }
                );

        styleComboBox(statusCombo);

        formPanel.add(statusCombo);

        formPanel.add(
                Box.createVerticalStrut(10)
        );

        // Description
        formPanel.add(
                createLabel("Description")
        );

        descriptionArea =
                new JTextArea();

        descriptionArea.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        13
                )
        );

        descriptionArea.setLineWrap(true);
        descriptionArea.setWrapStyleWord(true);

        JScrollPane descriptionScroll =
                new JScrollPane(
                        descriptionArea
                );

        descriptionScroll.setPreferredSize(
                new Dimension(300, 70)
        );

        descriptionScroll.setMaximumSize(
                new Dimension(
                        Integer.MAX_VALUE,
                        70
                )
        );

        formPanel.add(descriptionScroll);

        formPanel.add(
                Box.createVerticalStrut(15)
        );

        // =====================================================
        // BUTTONS
        // =====================================================

        JPanel buttonPanel =
                new JPanel(
                        new GridLayout(
                                3, 2, 8, 8
                        )
                );

        buttonPanel.setOpaque(false);

        JButton addButton =
                createButton(
                        "Add Record",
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

        JButton completeButton =
                createButton(
                        "Complete Maintenance",
                        new Color(20, 130, 95)
                );

        JButton clearButton =
                createButton(
                        "Clear",
                        new Color(90, 100, 115)
                );

        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(completeButton);
        buttonPanel.add(clearButton);

        // Empty sixth position
        buttonPanel.add(
                new JLabel()
        );

        formPanel.add(buttonPanel);

        // =====================================================
        // BUTTON ACTIONS
        // =====================================================

        addButton.addActionListener(
                e -> addMaintenance()
        );

        updateButton.addActionListener(
                e -> updateMaintenance()
        );

        deleteButton.addActionListener(
                e -> deleteMaintenance()
        );

        completeButton.addActionListener(
                e -> completeMaintenance()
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

        JButton costButton =
                createButton(
                        "Total Cost",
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
        searchButtons.add(costButton);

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
                            "Service Type",
                            "Service Date",
                            "Description",
                            "Cost",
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

        maintenanceTable =
                new JTable(tableModel);

        maintenanceTable.setRowHeight(32);

        maintenanceTable.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        13
                )
        );

        maintenanceTable.getTableHeader()
                .setFont(
                        new Font(
                                "Segoe UI",
                                Font.BOLD,
                                13
                        )
                );

        maintenanceTable.getTableHeader()
                .setBackground(
                        new Color(35, 50, 75)
                );

        maintenanceTable.getTableHeader()
                .setForeground(Color.WHITE);

        maintenanceTable.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        maintenanceTable.setGridColor(
                new Color(225, 228, 233)
        );

        JScrollPane scrollPane =
                new JScrollPane(
                        maintenanceTable
                );

        tablePanel.add(
                scrollPane,
                BorderLayout.CENTER
        );

        // =====================================================
        // TABLE ACTIONS
        // =====================================================

        searchButton.addActionListener(
                e -> searchMaintenance()
        );

        refreshButton.addActionListener(
                e -> {
                    loadVehicles();
                    loadMaintenance();
                }
        );

        costButton.addActionListener(
                e -> showTotalCost()
        );

        searchField.addActionListener(
                e -> searchMaintenance()
        );

        maintenanceTable.getSelectionModel()
                .addListSelectionListener(e -> {

                    if (!e.getValueIsAdjusting()) {
                        selectMaintenance();
                    }

                });

        // =====================================================
        // ADD TO MAIN PANEL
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
    // ADD MAINTENANCE
    // =========================================================

    private void addMaintenance() {

        if (!validateForm()) {
            return;
        }

        Vehicle vehicle =
                (Vehicle) vehicleCombo.getSelectedItem();

        MaintenanceRecord record =
                createRecordFromForm();

        record.setVehicleId(
                vehicle.getVehicleId()
        );

        boolean success =
                fleetManager.addMaintenance(record);

        if (success) {

            JOptionPane.showMessageDialog(
                    this,
                    "Maintenance record added successfully!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
            );

            clearForm();
            loadVehicles();
            loadMaintenance();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Failed to add maintenance record.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // =========================================================
    // UPDATE
    // =========================================================

    private void updateMaintenance() {

        if (selectedMaintenanceId == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select a maintenance record first.",
                    "No Record Selected",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        if (!validateForm()) {
            return;
        }

        Vehicle vehicle =
                (Vehicle) vehicleCombo.getSelectedItem();

        MaintenanceRecord record =
                createRecordFromForm();

        record.setMaintenanceId(
                selectedMaintenanceId
        );

        record.setVehicleId(
                vehicle.getVehicleId()
        );

        boolean success =
                fleetManager.updateMaintenance(
                        record
                );

        if (success) {

            JOptionPane.showMessageDialog(
                    this,
                    "Maintenance record updated successfully!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
            );

            clearForm();
            loadVehicles();
            loadMaintenance();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Failed to update maintenance record.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // =========================================================
    // DELETE
    // =========================================================

    private void deleteMaintenance() {

        if (selectedMaintenanceId == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select a maintenance record first.",
                    "No Record Selected",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        int answer =
                JOptionPane.showConfirmDialog(
                        this,
                        "Are you sure you want to delete this maintenance record?",
                        "Confirm Delete",
                        JOptionPane.YES_NO_OPTION,
                        JOptionPane.WARNING_MESSAGE
                );

        if (answer != JOptionPane.YES_OPTION) {
            return;
        }

        boolean success =
                fleetManager.deleteMaintenance(
                        selectedMaintenanceId
                );

        if (success) {

            JOptionPane.showMessageDialog(
                    this,
                    "Maintenance record deleted successfully!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
            );

            clearForm();
            loadVehicles();
            loadMaintenance();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Failed to delete maintenance record.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // =========================================================
    // COMPLETE MAINTENANCE
    // =========================================================

    private void completeMaintenance() {

        if (selectedMaintenanceId == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select a maintenance record first.",
                    "No Record Selected",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        MaintenanceRecord record =
                fleetManager.findMaintenanceById(
                        selectedMaintenanceId
                );

        if (record == null) {

            JOptionPane.showMessageDialog(
                    this,
                    "The selected maintenance record could not be found.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );

            return;
        }

        if ("Completed".equalsIgnoreCase(
                record.getStatus())) {

            JOptionPane.showMessageDialog(
                    this,
                    "This maintenance record is already completed.",
                    "Already Completed",
                    JOptionPane.INFORMATION_MESSAGE
            );

            return;
        }

        Vehicle vehicle =
                fleetManager.findVehicleById(
                        record.getVehicleId()
                );

        String vehicleText =
                vehicle != null
                ? vehicle.toString()
                : "Vehicle #" + record.getVehicleId();

        int answer =
                JOptionPane.showConfirmDialog(
                        this,
                        "Complete maintenance for:\n\n"
                        + vehicleText
                        + "\n\nService: "
                        + record.getServiceType()
                        + "\n\nThe vehicle will be returned to "
                        + "Available status.",
                        "Complete Maintenance",
                        JOptionPane.YES_NO_OPTION,
                        JOptionPane.QUESTION_MESSAGE
                );

        if (answer != JOptionPane.YES_OPTION) {
            return;
        }

        boolean success =
                fleetManager.completeMaintenance(
                        selectedMaintenanceId
                );

        if (success) {

            JOptionPane.showMessageDialog(
                    this,
                    "Maintenance completed successfully!\n\n"
                    + "The vehicle is now Available.",
                    "Maintenance Completed",
                    JOptionPane.INFORMATION_MESSAGE
            );

            clearForm();
            loadVehicles();
            loadMaintenance();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Failed to complete maintenance.\n\n"
                    + "Please check the record and try again.",
                    "Completion Failed",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // =========================================================
    // CREATE RECORD
    // =========================================================

    private MaintenanceRecord createRecordFromForm() {

        MaintenanceRecord record =
                new MaintenanceRecord();

        record.setServiceType(
                serviceTypeCombo.getSelectedItem()
                        .toString()
        );

        record.setServiceDate(
                serviceDateField.getText().trim()
        );

        record.setDescription(
                descriptionArea.getText().trim()
        );

        record.setCost(
                Double.parseDouble(
                        costField.getText().trim()
                )
        );

        record.setStatus(
                statusCombo.getSelectedItem()
                        .toString()
        );

        return record;
    }

    // =========================================================
    // LOAD MAINTENANCE
    // =========================================================

    private void loadMaintenance() {

        List<MaintenanceRecord> records =
                fleetManager.getMaintenanceRecords();

        displayMaintenance(records);
    }

    // =========================================================
    // DISPLAY MAINTENANCE
    // =========================================================

    private void displayMaintenance(
            List<MaintenanceRecord> records
    ) {

        tableModel.setRowCount(0);

        for (MaintenanceRecord record : records) {

            Vehicle vehicle =
                    fleetManager.findVehicleById(
                            record.getVehicleId()
                    );

            String vehicleText =
                    vehicle != null
                    ? vehicle.toString()
                    : "Vehicle #"
                      + record.getVehicleId();

            tableModel.addRow(
                    new Object[]{
                        record.getMaintenanceId(),
                        vehicleText,
                        record.getServiceType(),
                        record.getServiceDate(),
                        record.getDescription(),
                        String.format(
                                "%.2f",
                                record.getCost()
                        ),
                        record.getStatus()
                    }
            );
        }
    }

    // =========================================================
    // SEARCH
    // =========================================================

    private void searchMaintenance() {

        String keyword =
                searchField.getText().trim();

        if (keyword.isEmpty()) {

            loadMaintenance();
            return;
        }

        List<MaintenanceRecord> records =
                fleetManager.searchMaintenance(
                        keyword
                );

        displayMaintenance(records);
    }

    // =========================================================
    // SELECT RECORD
    // =========================================================

    private void selectMaintenance() {

        int selectedRow =
                maintenanceTable.getSelectedRow();

        if (selectedRow == -1) {
            return;
        }

        selectedMaintenanceId =
                Integer.parseInt(
                        tableModel.getValueAt(
                                selectedRow,
                                0
                        ).toString()
                );

        MaintenanceRecord record =
                fleetManager.findMaintenanceById(
                        selectedMaintenanceId
                );

        if (record == null) {
            return;
        }

        selectVehicle(
                record.getVehicleId()
        );

        serviceTypeCombo.setSelectedItem(
                record.getServiceType()
        );

        serviceDateField.setText(
                record.getServiceDate()
        );

        descriptionArea.setText(
                record.getDescription()
        );

        costField.setText(
                String.valueOf(
                        record.getCost()
                )
        );

        statusCombo.setSelectedItem(
                record.getStatus()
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
    // TOTAL COST
    // =========================================================

    private void showTotalCost() {

        double total =
                fleetManager.getTotalMaintenanceCost();

        JOptionPane.showMessageDialog(
                this,
                String.format(
                        "Total Maintenance Cost: %.2f",
                        total
                ),
                "Maintenance Cost",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    // =========================================================
    // CLEAR
    // =========================================================

    private void clearForm() {

        selectedMaintenanceId = -1;

        if (vehicleCombo.getItemCount() > 0) {
            vehicleCombo.setSelectedIndex(0);
        }

        serviceTypeCombo.setSelectedIndex(0);

        serviceDateField.setText("");
        costField.setText("");
        descriptionArea.setText("");

        statusCombo.setSelectedIndex(0);

        maintenanceTable.clearSelection();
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

        // Validate service date
        String date =
                serviceDateField.getText().trim();

        if (date.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter the service date.",
                    "Validation Error",
                    JOptionPane.WARNING_MESSAGE
            );

            serviceDateField.requestFocus();
            return false;
        }

        try {

            java.time.LocalDate.parse(date);

        } catch (java.time.format.DateTimeParseException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter the service date in the format:\n"
                    + "YYYY-MM-DD\n\n"
                    + "Example: 2026-10-05",
                    "Invalid Date",
                    JOptionPane.WARNING_MESSAGE
            );

            serviceDateField.requestFocus();
            return false;
        }

        // Validate maintenance cost
        String costText =
                costField.getText().trim();

        if (costText.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter the maintenance cost.",
                    "Validation Error",
                    JOptionPane.WARNING_MESSAGE
            );

            costField.requestFocus();
            return false;
        }

        try {

            double cost =
                    Double.parseDouble(costText);

            if (cost < 0) {

                JOptionPane.showMessageDialog(
                        this,
                        "Maintenance cost cannot be negative.",
                        "Validation Error",
                        JOptionPane.WARNING_MESSAGE
                );

                costField.requestFocus();
                return false;
            }

            if (cost > 100000000) {

                JOptionPane.showMessageDialog(
                        this,
                        "Please enter a realistic maintenance cost.",
                        "Invalid Cost",
                        JOptionPane.WARNING_MESSAGE
                );

                costField.requestFocus();
                return false;
            }

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter a valid numerical cost.",
                    "Validation Error",
                    JOptionPane.WARNING_MESSAGE
            );

            costField.requestFocus();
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