package com.drivehub.ui;

import com.drivehub.model.Car;
import com.drivehub.model.Motorcycle;
import com.drivehub.model.Truck;
import com.drivehub.model.Vehicle;
import com.drivehub.service.FleetManager;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class VehicleFrame extends JFrame {

    private final FleetManager fleetManager;

    private JTextField plateField;
    private JTextField makeField;
    private JTextField modelField;
    private JTextField yearField;
    private JTextField colorField;

    private JTextArea descriptionField;

    private JComboBox<String> typeCombo;
    private JComboBox<String> fuelCombo;
    private JComboBox<String> statusCombo;

    private JTextField searchField;

    private JTable vehicleTable;
    private DefaultTableModel tableModel;

    private int selectedVehicleId = -1;

    public VehicleFrame(FleetManager fleetManager) {

        this.fleetManager = fleetManager;

        setTitle("DriveHub - Vehicle Management");
        setSize(1250, 760);
        setLocationRelativeTo(null);

        setDefaultCloseOperation(
                JFrame.DISPOSE_ON_CLOSE
        );

        setMinimumSize(
                new Dimension(1100, 700)
        );

        createUI();
        loadVehicles();
    }

    // =====================================================
    // MAIN UI
    // =====================================================

    private void createUI() {

        JPanel mainPanel =
                new JPanel(new BorderLayout());

        mainPanel.setBackground(
                new Color(241, 245, 249)
        );

        mainPanel.add(
                createHeader(),
                BorderLayout.NORTH
        );

        mainPanel.add(
                createCenterPanel(),
                BorderLayout.CENTER
        );

        add(mainPanel);
    }

    // =====================================================
    // HEADER
    // =====================================================

    private JPanel createHeader() {

        JPanel header =
                new JPanel(new BorderLayout());

        header.setBackground(
                new Color(15, 23, 42)
        );

        header.setBorder(
                BorderFactory.createEmptyBorder(
                        18,
                        25,
                        18,
                        25
                )
        );

        JLabel title =
                new JLabel("Vehicle Management");

        title.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        25
                )
        );

        title.setForeground(Color.WHITE);

        JLabel subtitle =
                new JLabel(
                        "Add, update, delete and manage fleet vehicles"
                );

        subtitle.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        13
                )
        );

        subtitle.setForeground(
                new Color(148, 163, 184)
        );

        JPanel titlePanel =
                new JPanel();

        titlePanel.setOpaque(false);

        titlePanel.setLayout(
                new BoxLayout(
                        titlePanel,
                        BoxLayout.Y_AXIS
                )
        );

        titlePanel.add(title);

        titlePanel.add(
                Box.createVerticalStrut(4)
        );

        titlePanel.add(subtitle);

        header.add(
                titlePanel,
                BorderLayout.WEST
        );

        return header;
    }

    // =====================================================
    // CENTER
    // =====================================================

    private JPanel createCenterPanel() {

        JPanel center =
                new JPanel(
                        new BorderLayout(
                                15,
                                15
                        )
                );

        center.setBackground(
                new Color(241, 245, 249)
        );

        center.setBorder(
                BorderFactory.createEmptyBorder(
                        20,
                        20,
                        20,
                        20
                )
        );

        center.add(
                createFormPanel(),
                BorderLayout.WEST
        );

        center.add(
                createTablePanel(),
                BorderLayout.CENTER
        );

        return center;
    }

    // =====================================================
    // FORM PANEL
    // =====================================================

    private JPanel createFormPanel() {

        JPanel form =
                new JPanel();

        form.setPreferredSize(
                new Dimension(390, 600)
        );

        form.setBackground(Color.WHITE);

        form.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(226, 232, 240)
                        ),
                        BorderFactory.createEmptyBorder(
                                18,
                                18,
                                18,
                                18
                        )
                )
        );

        form.setLayout(
                new BorderLayout(
                        0,
                        10
                )
        );

        // =================================================
        // FORM TITLE
        // =================================================

        JLabel formTitle =
                new JLabel("Vehicle Details");

        formTitle.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        19
                )
        );

        formTitle.setForeground(
                new Color(15, 23, 42)
        );

        form.add(
                formTitle,
                BorderLayout.NORTH
        );

        // =================================================
        // FIELDS PANEL
        // =================================================

        JPanel fieldsPanel =
                new JPanel();

        fieldsPanel.setOpaque(false);

        fieldsPanel.setLayout(
                new BoxLayout(
                        fieldsPanel,
                        BoxLayout.Y_AXIS
                )
        );

        // CREATE FIELDS

        plateField = createTextField();
        makeField = createTextField();
        modelField = createTextField();
        yearField = createTextField();
        colorField = createTextField();

        typeCombo =
                new JComboBox<>(
                        new String[]{
                                "Car",
                                "Truck",
                                "Motorcycle"
                        }
                );

        fuelCombo =
                new JComboBox<>(
                        new String[]{
                                "Petrol",
                                "Diesel",
                                "Electric",
                                "Hybrid"
                        }
                );

        statusCombo =
                new JComboBox<>(
                        new String[]{
                                "Available",
                                "Booked",
                                "Maintenance",
                                "Unavailable"
                        }
                );

        // =================================================
        // ROW 1
        // =================================================

        JPanel row1 =
                createTwoColumnRow();

        row1.add(
                createLabeledPanel(
                        "Plate Number",
                        plateField
                )
        );

        row1.add(
                createLabeledPanel(
                        "Make",
                        makeField
                )
        );

        fieldsPanel.add(row1);

        fieldsPanel.add(
                Box.createVerticalStrut(8)
        );

        // =================================================
        // ROW 2
        // =================================================

        JPanel row2 =
                createTwoColumnRow();

        row2.add(
                createLabeledPanel(
                        "Model",
                        modelField
                )
        );

        row2.add(
                createLabeledPanel(
                        "Vehicle Type",
                        typeCombo
                )
        );

        fieldsPanel.add(row2);

        fieldsPanel.add(
                Box.createVerticalStrut(8)
        );

        // =================================================
        // ROW 3
        // =================================================

        JPanel row3 =
                createTwoColumnRow();

        row3.add(
                createLabeledPanel(
                        "Year",
                        yearField
                )
        );

        row3.add(
                createLabeledPanel(
                        "Color",
                        colorField
                )
        );

        fieldsPanel.add(row3);

        fieldsPanel.add(
                Box.createVerticalStrut(8)
        );

        // =================================================
        // ROW 4
        // =================================================

        JPanel row4 =
                createTwoColumnRow();

        row4.add(
                createLabeledPanel(
                        "Fuel Type",
                        fuelCombo
                )
        );

        row4.add(
                createLabeledPanel(
                        "Status",
                        statusCombo
                )
        );

        fieldsPanel.add(row4);

        fieldsPanel.add(
                Box.createVerticalStrut(10)
        );

        // =================================================
        // DESCRIPTION
        // =================================================

        JLabel descriptionLabel =
                new JLabel("Description");

        descriptionLabel.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        12
                )
        );

        descriptionLabel.setForeground(
                new Color(71, 85, 105)
        );

        fieldsPanel.add(
                descriptionLabel
        );

        fieldsPanel.add(
                Box.createVerticalStrut(5)
        );

        descriptionField =
                new JTextArea();

        descriptionField.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        13
                )
        );

        descriptionField.setLineWrap(true);

        descriptionField.setWrapStyleWord(true);

        descriptionField.setRows(4);

        descriptionField.setColumns(20);

        descriptionField.setBackground(
                Color.WHITE
        );

        descriptionField.setBorder(
                BorderFactory.createEmptyBorder(
                        6,
                        8,
                        6,
                        8
                )
        );

        JScrollPane descriptionScroll =
                new JScrollPane(
                        descriptionField
                );

        descriptionScroll.setPreferredSize(
                new Dimension(
                        350,
                        90
                )
        );

        descriptionScroll.setMinimumSize(
                new Dimension(
                        350,
                        90
                )
        );

        descriptionScroll.setMaximumSize(
                new Dimension(
                        Integer.MAX_VALUE,
                        90
                )
        );

        fieldsPanel.add(
                descriptionScroll
        );

        form.add(
                fieldsPanel,
                BorderLayout.CENTER
        );

        // =================================================
        // BUTTON PANEL
        // =================================================

        JPanel buttonPanel =
                new JPanel(
                        new GridLayout(
                                2,
                                2,
                                8,
                                8
                        )
                );

        buttonPanel.setOpaque(false);

        buttonPanel.setPreferredSize(
                new Dimension(
                        350,
                        75
                )
        );

        JButton addButton =
                createButton(
                        "Add Vehicle",
                        new Color(14, 165, 233)
                );

        JButton updateButton =
                createButton(
                        "Update",
                        new Color(34, 197, 94)
                );

        JButton deleteButton =
                createButton(
                        "Delete",
                        new Color(239, 68, 68)
                );

        JButton clearButton =
                createButton(
                        "Clear",
                        new Color(71, 85, 105)
                );

        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(clearButton);

        form.add(
                buttonPanel,
                BorderLayout.SOUTH
        );

        // =================================================
        // BUTTON ACTIONS
        // =================================================

        addButton.addActionListener(
                e -> addVehicle()
        );

        updateButton.addActionListener(
                e -> updateVehicle()
        );

        deleteButton.addActionListener(
                e -> deleteVehicle()
        );

        clearButton.addActionListener(
                e -> clearForm()
        );

        return form;
    }

    // =====================================================
    // TWO COLUMN ROW
    // =====================================================

    private JPanel createTwoColumnRow() {

        JPanel row =
                new JPanel(
                        new GridLayout(
                                1,
                                2,
                                12,
                                0
                        )
                );

        row.setOpaque(false);

        row.setMaximumSize(
                new Dimension(
                        Integer.MAX_VALUE,
                        58
                )
        );

        return row;
    }

    // =====================================================
    // LABELED FIELD
    // =====================================================

    private JPanel createLabeledPanel(
            String labelText,
            JComponent component
    ) {

        JPanel panel =
                new JPanel(
                        new BorderLayout(
                                0,
                                4
                        )
                );

        panel.setOpaque(false);

        JLabel label =
                new JLabel(labelText);

        label.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        11
                )
        );

        label.setForeground(
                new Color(71, 85, 105)
        );

        panel.add(
                label,
                BorderLayout.NORTH
        );

        panel.add(
                component,
                BorderLayout.CENTER
        );

        return panel;
    }

    // =====================================================
    // TABLE PANEL
    // =====================================================

    private JPanel createTablePanel() {

        JPanel panel =
                new JPanel(
                        new BorderLayout(
                                10,
                                10
                        )
                );

        panel.setBackground(Color.WHITE);

        panel.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(226, 232, 240)
                        ),
                        BorderFactory.createEmptyBorder(
                                15,
                                15,
                                15,
                                15
                        )
                )
        );

        // =================================================
        // SEARCH
        // =================================================

        JPanel searchPanel =
                new JPanel(
                        new BorderLayout(
                                10,
                                0
                        )
                );

        searchPanel.setOpaque(false);

        JLabel searchLabel =
                new JLabel("Search:");

        searchLabel.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        12
                )
        );

        searchField =
                new JTextField();

        searchField.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        13
                )
        );

        JButton searchButton =
                createButton(
                        "Search",
                        new Color(14, 165, 233)
                );

        JButton refreshButton =
                createButton(
                        "Refresh",
                        new Color(71, 85, 105)
                );

        searchPanel.add(
                searchLabel,
                BorderLayout.WEST
        );

        searchPanel.add(
                searchField,
                BorderLayout.CENTER
        );

        JPanel searchButtons =
                new JPanel(
                        new GridLayout(
                                1,
                                2,
                                5,
                                0
                        )
                );

        searchButtons.setOpaque(false);

        searchButtons.add(searchButton);
        searchButtons.add(refreshButton);

        searchPanel.add(
                searchButtons,
                BorderLayout.EAST
        );

        panel.add(
                searchPanel,
                BorderLayout.NORTH
        );

        // =================================================
        // TABLE
        // =================================================

        String[] columns = {
                "ID",
                "Plate",
                "Make",
                "Model",
                "Type",
                "Year",
                "Color",
                "Fuel",
                "Status"
        };

        tableModel =
                new DefaultTableModel(
                        columns,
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

        vehicleTable =
                new JTable(tableModel);

        vehicleTable.setRowHeight(30);

        vehicleTable.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        13
                )
        );

        vehicleTable.getTableHeader().setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        13
                )
        );

        vehicleTable.getTableHeader().setBackground(
                new Color(15, 23, 42)
        );

        vehicleTable.getTableHeader().setForeground(
                Color.WHITE
        );

        vehicleTable.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        vehicleTable.getSelectionModel()
                .addListSelectionListener(
                        e -> {

                            if (!e.getValueIsAdjusting()) {
                                loadSelectedVehicle();
                            }
                        }
                );

        JScrollPane scrollPane =
                new JScrollPane(
                        vehicleTable
                );

        panel.add(
                scrollPane,
                BorderLayout.CENTER
        );

        // =================================================
        // SEARCH ACTIONS
        // =================================================

        searchButton.addActionListener(
                e -> searchVehicles()
        );

        refreshButton.addActionListener(
                e -> {

                    searchField.setText("");

                    loadVehicles();
                }
        );

        searchField.addActionListener(
                e -> searchVehicles()
        );

        return panel;
    }

    // =====================================================
    // ADD VEHICLE
    // =====================================================

    private void addVehicle() {

        if (!validateForm()) {
            return;
        }

        try {

            Vehicle vehicle =
                    createVehicleFromForm();

            boolean success =
                    fleetManager.addVehicle(
                            vehicle
                    );

            if (success) {

                JOptionPane.showMessageDialog(
                        this,
                        "Vehicle added successfully.",
                        "DriveHub",
                        JOptionPane.INFORMATION_MESSAGE
                );

                clearForm();

                loadVehicles();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Unable to add vehicle.\n"
                        + "The plate number may already exist.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Error adding vehicle:\n"
                    + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // =====================================================
    // UPDATE
    // =====================================================

    private void updateVehicle() {

        if (selectedVehicleId == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select a vehicle from the table first.",
                    "Update Vehicle",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        if (!validateForm()) {
            return;
        }

        try {

            Vehicle vehicle =
                    createVehicleFromForm();

            vehicle.setVehicleId(
                    selectedVehicleId
            );

            boolean success =
                    fleetManager.updateVehicle(
                            vehicle
                    );

            if (success) {

                JOptionPane.showMessageDialog(
                        this,
                        "Vehicle updated successfully.",
                        "DriveHub",
                        JOptionPane.INFORMATION_MESSAGE
                );

                clearForm();

                loadVehicles();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Vehicle update failed.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Error updating vehicle:\n"
                    + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // =====================================================
    // DELETE
    // =====================================================

    private void deleteVehicle() {

        if (selectedVehicleId == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select a vehicle first.",
                    "Delete Vehicle",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        int answer =
                JOptionPane.showConfirmDialog(
                        this,
                        "Are you sure you want to delete this vehicle?",
                        "Confirm Delete",
                        JOptionPane.YES_NO_OPTION,
                        JOptionPane.WARNING_MESSAGE
                );

        if (answer != JOptionPane.YES_OPTION) {
            return;
        }

        boolean success =
                fleetManager.deleteVehicle(
                        selectedVehicleId
                );

        if (success) {

            JOptionPane.showMessageDialog(
                    this,
                    "Vehicle deleted successfully.",
                    "DriveHub",
                    JOptionPane.INFORMATION_MESSAGE
            );

            clearForm();

            loadVehicles();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Vehicle could not be deleted.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // =====================================================
    // SEARCH
    // =====================================================

    private void searchVehicles() {

        String keyword =
                searchField.getText().trim();

        if (keyword.isEmpty()) {

            loadVehicles();

            return;
        }

        List<Vehicle> vehicles =
                fleetManager.searchVehicles(
                        keyword
                );

        displayVehicles(vehicles);
    }

    // =====================================================
    // LOAD VEHICLES
    // =====================================================

    private void loadVehicles() {

        List<Vehicle> vehicles =
                fleetManager.getVehicles();

        displayVehicles(vehicles);
    }

    // =====================================================
    // DISPLAY VEHICLES
    // =====================================================

    private void displayVehicles(
            List<Vehicle> vehicles
    ) {

        tableModel.setRowCount(0);

        for (Vehicle vehicle : vehicles) {

            tableModel.addRow(
                    new Object[]{
                            vehicle.getVehicleId(),
                            vehicle.getPlateNumber(),
                            vehicle.getMake(),
                            vehicle.getModel(),
                            vehicle.getVehicleType(),
                            vehicle.getYear(),
                            vehicle.getColor(),
                            vehicle.getFuelType(),
                            vehicle.getStatus()
                    }
            );
        }
    }

    // =====================================================
    // SELECT VEHICLE
    // =====================================================

    private void loadSelectedVehicle() {

        int row =
                vehicleTable.getSelectedRow();

        if (row == -1) {
            return;
        }

        selectedVehicleId =
                (int) tableModel.getValueAt(
                        row,
                        0
                );

        Vehicle vehicle =
                fleetManager.findVehicleById(
                        selectedVehicleId
                );

        if (vehicle == null) {
            return;
        }

        plateField.setText(
                vehicle.getPlateNumber()
        );

        makeField.setText(
                vehicle.getMake()
        );

        modelField.setText(
                vehicle.getModel()
        );

        typeCombo.setSelectedItem(
                vehicle.getVehicleType()
        );

        yearField.setText(
                String.valueOf(
                        vehicle.getYear()
                )
        );

        colorField.setText(
                vehicle.getColor()
        );

        fuelCombo.setSelectedItem(
                vehicle.getFuelType()
        );

        statusCombo.setSelectedItem(
                vehicle.getStatus()
        );

        descriptionField.setText(
                vehicle.getDescription()
        );
    }

    // =====================================================
    // CREATE VEHICLE
    // =====================================================

    private Vehicle createVehicleFromForm() {

        String plate =
                plateField.getText().trim();

        String make =
                makeField.getText().trim();

        String model =
                modelField.getText().trim();

        int year =
                Integer.parseInt(
                        yearField.getText().trim()
                );

        String color =
                colorField.getText().trim();

        String fuel =
                fuelCombo.getSelectedItem()
                        .toString();

        String status =
                statusCombo.getSelectedItem()
                        .toString();

        String description =
                descriptionField.getText().trim();

        String type =
                typeCombo.getSelectedItem()
                        .toString();

        switch (type) {

            case "Car":

                return new Car(
                        0,
                        plate,
                        make,
                        model,
                        year,
                        color,
                        fuel,
                        status,
                        description
                );

            case "Truck":

                return new Truck(
                        0,
                        plate,
                        make,
                        model,
                        year,
                        color,
                        fuel,
                        status,
                        description
                );

            case "Motorcycle":

                return new Motorcycle(
                        0,
                        plate,
                        make,
                        model,
                        year,
                        color,
                        fuel,
                        status,
                        description
                );

            default:

                throw new IllegalArgumentException(
                        "Invalid vehicle type."
                );
        }
    }

    // =====================================================
    // VALIDATE
    // =====================================================

   private boolean validateForm() {

    String plateNumber = plateField.getText().trim();
    String make = makeField.getText().trim();
    String model = modelField.getText().trim();
    String yearText = yearField.getText().trim();

    // Check required fields
    if (plateNumber.isEmpty()
            || make.isEmpty()
            || model.isEmpty()
            || yearText.isEmpty()) {

        JOptionPane.showMessageDialog(
                this,
                "Please fill in Plate Number, Make, "
                + "Model and Year.",
                "Missing Information",
                JOptionPane.WARNING_MESSAGE
        );

        return false;
    }

    // Validate plate number length
    if (plateNumber.length() < 3 || plateNumber.length() > 15) {

        JOptionPane.showMessageDialog(
                this,
                "Plate Number must contain between 3 and 15 characters.",
                "Invalid Plate Number",
                JOptionPane.WARNING_MESSAGE
        );

        return false;
    }

    // Validate year
    try {

        int year = Integer.parseInt(yearText);

        if (year < 1900 || year > 2100) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter a valid vehicle year "
                    + "between 1900 and 2100.",
                    "Invalid Year",
                    JOptionPane.WARNING_MESSAGE
            );

            return false;
        }

    } catch (NumberFormatException e) {

        JOptionPane.showMessageDialog(
                this,
                "Year must contain numbers only.",
                "Invalid Year",
                JOptionPane.WARNING_MESSAGE
        );

        return false;
    }

    return true;
}
    // =====================================================
    // CLEAR FORM
    // =====================================================

    private void clearForm() {

        selectedVehicleId = -1;

        plateField.setText("");
        makeField.setText("");
        modelField.setText("");
        yearField.setText("");
        colorField.setText("");

        descriptionField.setText("");

        typeCombo.setSelectedIndex(0);
        fuelCombo.setSelectedIndex(0);
        statusCombo.setSelectedIndex(0);

        vehicleTable.clearSelection();

        plateField.requestFocus();
    }

    // =====================================================
    // TEXT FIELD
    // =====================================================

    private JTextField createTextField() {

        JTextField field =
                new JTextField();

        field.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        13
                )
        );

        field.setPreferredSize(
                new Dimension(
                        150,
                        32
                )
        );

        field.setMinimumSize(
                new Dimension(
                        100,
                        32
                )
        );

        return field;
    }

    // =====================================================
    // BUTTON
    // =====================================================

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

        button.setBorder(
                BorderFactory.createEmptyBorder(
                        8,
                        12,
                        8,
                        12
                )
        );

        return button;
    }
}