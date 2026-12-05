package com.drivehub.ui;

import com.drivehub.model.Driver;
import com.drivehub.service.FleetManager;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class DriverFrame extends JFrame {

    private final FleetManager fleetManager;

    private JTextField nameField;
    private JTextField phoneField;
    private JTextField licenseField;
    private JComboBox<String> statusCombo;
    private JTextField searchField;

    private JTable driverTable;
    private DefaultTableModel tableModel;

    private int selectedDriverId = -1;

    public DriverFrame(FleetManager fleetManager) {

        this.fleetManager = fleetManager;

        setTitle("DriveHub - Driver Management");
        setSize(1100, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        buildInterface();
        loadDrivers();
    }

    private void buildInterface() {

        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBackground(new Color(245, 247, 250));
        mainPanel.setBorder(new EmptyBorder(20, 20, 20, 20));

        // =====================================================
        // HEADER
        // =====================================================

        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setOpaque(false);

        JLabel titleLabel = new JLabel("Driver Management");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        titleLabel.setForeground(new Color(25, 35, 55));

        JLabel subtitleLabel = new JLabel(
                "Manage DriveHub drivers and license information"
        );
        subtitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subtitleLabel.setForeground(new Color(100, 110, 125));

        JPanel titlePanel = new JPanel();
        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));
        titlePanel.setOpaque(false);

        titlePanel.add(titleLabel);
        titlePanel.add(Box.createVerticalStrut(5));
        titlePanel.add(subtitleLabel);

        headerPanel.add(titlePanel, BorderLayout.WEST);

        JButton closeButton = createButton(
                "Close",
                new Color(90, 100, 115)
        );

        closeButton.addActionListener(e -> dispose());

        headerPanel.add(closeButton, BorderLayout.EAST);

        mainPanel.add(headerPanel, BorderLayout.NORTH);

        // =====================================================
        // FORM PANEL
        // =====================================================

        JPanel formPanel = new JPanel();
        formPanel.setLayout(new BoxLayout(formPanel, BoxLayout.Y_AXIS));
        formPanel.setBackground(Color.WHITE);
        formPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                        new Color(220, 225, 232)
                ),
                new EmptyBorder(20, 20, 20, 20)
        ));

        JLabel formTitle = new JLabel("Driver Details");
        formTitle.setFont(new Font("Segoe UI", Font.BOLD, 19));
        formTitle.setForeground(new Color(25, 35, 55));

        formPanel.add(formTitle);
        formPanel.add(Box.createVerticalStrut(20));

        // Name
        formPanel.add(createLabel("Full Name"));

        nameField = new JTextField();
        styleTextField(nameField);

        formPanel.add(nameField);
        formPanel.add(Box.createVerticalStrut(15));

        // Phone
        formPanel.add(createLabel("Phone Number"));

        phoneField = new JTextField();
        styleTextField(phoneField);

        formPanel.add(phoneField);
        formPanel.add(Box.createVerticalStrut(15));

        // License
        formPanel.add(createLabel("License Number"));

        licenseField = new JTextField();
        styleTextField(licenseField);

        formPanel.add(licenseField);
        formPanel.add(Box.createVerticalStrut(15));

        // Status
        formPanel.add(createLabel("Status"));

        statusCombo = new JComboBox<>(
                new String[]{
                    "Available",
                    "Unavailable",
                    "On Duty",
                    "Inactive"
                }
        );

        styleComboBox(statusCombo);

        formPanel.add(statusCombo);
        formPanel.add(Box.createVerticalStrut(25));

        // Buttons
        JPanel buttonPanel = new JPanel(new GridLayout(2, 2, 10, 10));
        buttonPanel.setOpaque(false);

        JButton addButton = createButton(
                "Add Driver",
                new Color(30, 120, 85)
        );

        JButton updateButton = createButton(
                "Update",
                new Color(35, 90, 150)
        );

        JButton deleteButton = createButton(
                "Delete",
                new Color(180, 55, 55)
        );

        JButton clearButton = createButton(
                "Clear",
                new Color(90, 100, 115)
        );

        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(clearButton);

        formPanel.add(buttonPanel);

        // Button actions
        addButton.addActionListener(e -> addDriver());
        updateButton.addActionListener(e -> updateDriver());
        deleteButton.addActionListener(e -> deleteDriver());
        clearButton.addActionListener(e -> clearForm());

        // =====================================================
        // TABLE PANEL
        // =====================================================

        JPanel tablePanel = new JPanel(new BorderLayout(10, 10));
        tablePanel.setBackground(Color.WHITE);
        tablePanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                        new Color(220, 225, 232)
                ),
                new EmptyBorder(15, 15, 15, 15)
        ));

        // Search area
        JPanel searchPanel = new JPanel(new BorderLayout(10, 0));
        searchPanel.setOpaque(false);

        JLabel searchLabel = new JLabel("Search:");
        searchLabel.setFont(
                new Font("Segoe UI", Font.BOLD, 14)
        );

        searchField = new JTextField();

        styleTextField(searchField);

        JButton searchButton = createButton(
                "Search",
                new Color(45, 75, 125)
        );

        JButton refreshButton = createButton(
                "Refresh",
                new Color(90, 100, 115)
        );

        JPanel searchButtons = new JPanel(
                new FlowLayout(FlowLayout.RIGHT, 8, 0)
        );

        searchButtons.setOpaque(false);

        searchButtons.add(searchButton);
        searchButtons.add(refreshButton);

        searchPanel.add(searchLabel, BorderLayout.WEST);
        searchPanel.add(searchField, BorderLayout.CENTER);
        searchPanel.add(searchButtons, BorderLayout.EAST);

        tablePanel.add(searchPanel, BorderLayout.NORTH);

        // Table
        tableModel = new DefaultTableModel(
                new Object[]{
                    "ID",
                    "Full Name",
                    "Phone",
                    "License Number",
                    "Status"
                }, 0
        ) {

            @Override
            public boolean isCellEditable(
                    int row,
                    int column
            ) {
                return false;
            }
        };

        driverTable = new JTable(tableModel);

        driverTable.setRowHeight(32);
        driverTable.setFont(
                new Font("Segoe UI", Font.PLAIN, 13)
        );

        driverTable.getTableHeader().setFont(
                new Font("Segoe UI", Font.BOLD, 13)
        );

        driverTable.getTableHeader().setBackground(
                new Color(35, 50, 75)
        );

        driverTable.getTableHeader().setForeground(Color.WHITE);

        driverTable.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        driverTable.setGridColor(
                new Color(225, 228, 233)
        );

        driverTable.getColumnModel()
                .getColumn(0)
                .setPreferredWidth(50);

        driverTable.getColumnModel()
                .getColumn(1)
                .setPreferredWidth(180);

        driverTable.getColumnModel()
                .getColumn(2)
                .setPreferredWidth(130);

        driverTable.getColumnModel()
                .getColumn(3)
                .setPreferredWidth(150);

        driverTable.getColumnModel()
                .getColumn(4)
                .setPreferredWidth(110);

        JScrollPane scrollPane = new JScrollPane(driverTable);

        tablePanel.add(
                scrollPane,
                BorderLayout.CENTER
        );

        // Search actions
        searchButton.addActionListener(
                e -> searchDrivers()
        );

        refreshButton.addActionListener(
                e -> loadDrivers()
        );

        searchField.addActionListener(
                e -> searchDrivers()
        );

        // Select table row
        driverTable.getSelectionModel()
                .addListSelectionListener(e -> {

                    if (!e.getValueIsAdjusting()) {
                        selectDriver();
                    }

                });

        // =====================================================
        // ADD TO MAIN WINDOW
        // =====================================================

        mainPanel.add(
                formPanel,
                BorderLayout.WEST
        );

        mainPanel.add(
                tablePanel,
                BorderLayout.CENTER
        );

        formPanel.setPreferredSize(
                new Dimension(330, 500)
        );

        setContentPane(mainPanel);
    }

    // =========================================================
    // ADD DRIVER
    // =========================================================

    private void addDriver() {

        if (!validateForm()) {
            return;
        }

        Driver driver = new Driver();

        driver.setFullName(
                nameField.getText().trim()
        );

        driver.setPhone(
                phoneField.getText().trim()
        );

        driver.setLicenseNumber(
                licenseField.getText().trim()
        );

        driver.setStatus(
                statusCombo.getSelectedItem().toString()
        );

        boolean success = fleetManager.addDriver(driver);

        if (success) {

            JOptionPane.showMessageDialog(
                    this,
                    "Driver added successfully!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
            );

            clearForm();
            loadDrivers();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Failed to add driver.\n"
                    + "Check whether the license number already exists.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // =========================================================
    // UPDATE DRIVER
    // =========================================================

    private void updateDriver() {

        if (selectedDriverId == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select a driver from the table first.",
                    "No Driver Selected",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        if (!validateForm()) {
            return;
        }

        Driver driver = new Driver();

        driver.setDriverId(selectedDriverId);

        driver.setFullName(
                nameField.getText().trim()
        );

        driver.setPhone(
                phoneField.getText().trim()
        );

        driver.setLicenseNumber(
                licenseField.getText().trim()
        );

        driver.setStatus(
                statusCombo.getSelectedItem().toString()
        );

        boolean success = fleetManager.updateDriver(driver);

        if (success) {

            JOptionPane.showMessageDialog(
                    this,
                    "Driver updated successfully!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
            );

            clearForm();
            loadDrivers();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Failed to update driver.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // =========================================================
    // DELETE DRIVER
    // =========================================================

    private void deleteDriver() {

        if (selectedDriverId == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select a driver first.",
                    "No Driver Selected",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        int answer = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete this driver?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );

        if (answer != JOptionPane.YES_OPTION) {
            return;
        }

        boolean success =
                fleetManager.deleteDriver(
                        selectedDriverId
                );

        if (success) {

            JOptionPane.showMessageDialog(
                    this,
                    "Driver deleted successfully!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
            );

            clearForm();
            loadDrivers();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Failed to delete driver.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // =========================================================
    // LOAD DRIVERS
    // =========================================================

    private void loadDrivers() {

        List<Driver> drivers =
                fleetManager.getDrivers();

        displayDrivers(drivers);
    }

    // =========================================================
    // SEARCH DRIVERS
    // =========================================================

    private void searchDrivers() {

        String keyword =
                searchField.getText().trim();

        if (keyword.isEmpty()) {

            loadDrivers();
            return;
        }

        List<Driver> drivers =
                fleetManager.searchDrivers(keyword);

        displayDrivers(drivers);
    }

    // =========================================================
    // DISPLAY DRIVERS
    // =========================================================

    private void displayDrivers(
            List<Driver> drivers
    ) {

        tableModel.setRowCount(0);

        for (Driver driver : drivers) {

            tableModel.addRow(
                    new Object[]{
                        driver.getDriverId(),
                        driver.getFullName(),
                        driver.getPhone(),
                        driver.getLicenseNumber(),
                        driver.getStatus()
                    }
            );
        }
    }

    // =========================================================
    // SELECT DRIVER
    // =========================================================

    private void selectDriver() {

        int selectedRow =
                driverTable.getSelectedRow();

        if (selectedRow == -1) {
            return;
        }

        selectedDriverId =
                Integer.parseInt(
                        tableModel.getValueAt(
                                selectedRow,
                                0
                        ).toString()
                );

        Driver driver =
                fleetManager.findDriverById(
                        selectedDriverId
                );

        if (driver == null) {
            return;
        }

        nameField.setText(
                driver.getFullName()
        );

        phoneField.setText(
                driver.getPhone()
        );

        licenseField.setText(
                driver.getLicenseNumber()
        );

        statusCombo.setSelectedItem(
                driver.getStatus()
        );
    }

    // =========================================================
    // CLEAR FORM
    // =========================================================

    private void clearForm() {

        selectedDriverId = -1;

        nameField.setText("");
        phoneField.setText("");
        licenseField.setText("");

        statusCombo.setSelectedIndex(0);

        driverTable.clearSelection();
    }

    // =========================================================
    // VALIDATION
    // =========================================================

  private boolean validateForm() {

    String name =
            nameField.getText().trim();

    String phone =
            phoneField.getText().trim();

    String license =
            licenseField.getText().trim();

    // Validate driver's name
    if (name.isEmpty()) {

        JOptionPane.showMessageDialog(
                this,
                "Please enter the driver's full name.",
                "Validation Error",
                JOptionPane.WARNING_MESSAGE
        );

        nameField.requestFocus();
        return false;
    }

    if (name.length() < 3) {

        JOptionPane.showMessageDialog(
                this,
                "Driver's name must contain at least 3 characters.",
                "Invalid Name",
                JOptionPane.WARNING_MESSAGE
        );

        nameField.requestFocus();
        return false;
    }

    // Validate phone number
    if (phone.isEmpty()) {

        JOptionPane.showMessageDialog(
                this,
                "Please enter the driver's phone number.",
                "Validation Error",
                JOptionPane.WARNING_MESSAGE
        );

        phoneField.requestFocus();
        return false;
    }

    // Allow numbers, spaces and + at the beginning
    if (!phone.matches("^\\+?[0-9 ]{10,15}$")) {

        JOptionPane.showMessageDialog(
                this,
                "Please enter a valid phone number.\n"
                + "Example: 0712345678 or +254712345678",
                "Invalid Phone Number",
                JOptionPane.WARNING_MESSAGE
        );

        phoneField.requestFocus();
        return false;
    }

    // Validate license number
    if (license.isEmpty()) {

        JOptionPane.showMessageDialog(
                this,
                "Please enter the driver's license number.",
                "Validation Error",
                JOptionPane.WARNING_MESSAGE
        );

        licenseField.requestFocus();
        return false;
    }

    if (license.length() < 3 || license.length() > 20) {

        JOptionPane.showMessageDialog(
                this,
                "License number must contain between 3 and 20 characters.",
                "Invalid License Number",
                JOptionPane.WARNING_MESSAGE
        );

        licenseField.requestFocus();
        return false;
    }

    return true;
}
    // =========================================================
    // UI HELPERS
    // =========================================================

    private JLabel createLabel(String text) {

        JLabel label = new JLabel(text);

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

        JButton button = new JButton(text);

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
            JComboBox<String> combo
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