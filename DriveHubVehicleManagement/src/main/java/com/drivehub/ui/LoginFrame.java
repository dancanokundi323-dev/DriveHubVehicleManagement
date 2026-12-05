package com.drivehub.ui;

import com.drivehub.util.Database;
import com.formdev.flatlaf.FlatDarkLaf;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.sql.Connection;
import java.sql.SQLException;

public class LoginFrame extends JFrame {

    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton loginButton;
    private JButton clearButton;
    private JLabel databaseStatusLabel;

    public LoginFrame() {

        FlatDarkLaf.setup();

        setTitle("DriveHub - Login");
        setSize(950, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        createLoginUI();
        checkDatabaseConnection();
    }

    // =========================================================
    // LOGIN UI
    // =========================================================

    private void createLoginUI() {

        JPanel mainPanel =
                new JPanel(new GridLayout(1, 2));

        mainPanel.setBackground(
                new Color(15, 23, 42)
        );

        mainPanel.add(createBrandPanel());
        mainPanel.add(createLoginPanel());

        add(mainPanel);
    }

    // =========================================================
    // BRAND PANEL
    // =========================================================

    private JPanel createBrandPanel() {

        JPanel panel = new JPanel();

        panel.setLayout(
                new BoxLayout(
                        panel,
                        BoxLayout.Y_AXIS
                )
        );

        panel.setBackground(
                new Color(15, 23, 42)
        );

        panel.setBorder(
                new EmptyBorder(
                        60,
                        55,
                        60,
                        55
                )
        );

        // Logo
        JLabel logo =
                new JLabel("DRIVEHUB");

        logo.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        42
                )
        );

        logo.setForeground(
                new Color(56, 189, 248)
        );

        logo.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        // Subtitle
        JLabel subtitle =
                new JLabel(
                        "<html><center>"
                        + "VEHICLE MANAGEMENT"
                        + "<br>SYSTEM"
                        + "</center></html>"
                );

        subtitle.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        20
                )
        );

        subtitle.setForeground(
                Color.WHITE
        );

        subtitle.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        // Description
        JLabel description =
                new JLabel(
                        "<html><center>"
                        + "Manage your vehicle fleet<br>"
                        + "drivers, bookings and<br>"
                        + "maintenance in one place."
                        + "</center></html>"
                );

        description.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        15
                )
        );

        description.setForeground(
                new Color(148, 163, 184)
        );

        description.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        // Feature information
        JLabel features =
                new JLabel(
                        "<html><center>"
                        + "✓ Vehicle Management<br>"
                        + "✓ Driver Management<br>"
                        + "✓ Booking Management<br>"
                        + "✓ Maintenance Tracking<br>"
                        + "✓ Reports & Analytics"
                        + "</center></html>"
                );

        features.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        13
                )
        );

        features.setForeground(
                new Color(203, 213, 225)
        );

        features.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        panel.add(
                Box.createVerticalGlue()
        );

        panel.add(logo);

        panel.add(
                Box.createVerticalStrut(12)
        );

        panel.add(subtitle);

        panel.add(
                Box.createVerticalStrut(30)
        );

        panel.add(description);

        panel.add(
                Box.createVerticalStrut(30)
        );

        panel.add(features);

        panel.add(
                Box.createVerticalGlue()
        );

        return panel;
    }

    // =========================================================
    // LOGIN PANEL
    // =========================================================

    private JPanel createLoginPanel() {

        JPanel panel = new JPanel();

        panel.setLayout(
                new BoxLayout(
                        panel,
                        BoxLayout.Y_AXIS
                )
        );

        panel.setBackground(
                new Color(30, 41, 59)
        );

        panel.setBorder(
                new EmptyBorder(
                        65,
                        75,
                        65,
                        75
                )
        );

        // Welcome
        JLabel welcomeLabel =
                new JLabel("Welcome Back");

        welcomeLabel.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        30
                )
        );

        welcomeLabel.setForeground(
                Color.WHITE
        );

        welcomeLabel.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        // Login description
        JLabel loginLabel =
                new JLabel(
                        "Sign in to continue to DriveHub"
                );

        loginLabel.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        14
                )
        );

        loginLabel.setForeground(
                new Color(148, 163, 184)
        );

        loginLabel.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        // =====================================================
        // USERNAME
        // =====================================================

        JLabel usernameLabel =
                createFieldLabel("Username");

        usernameField =
                new JTextField();

        usernameField.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        15
                )
        );

        usernameField.setMaximumSize(
                new Dimension(
                        Integer.MAX_VALUE,
                        42
                )
        );

        // =====================================================
        // PASSWORD
        // =====================================================

        JLabel passwordLabel =
                createFieldLabel("Password");

        passwordField =
                new JPasswordField();

        passwordField.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        15
                )
        );

        passwordField.setMaximumSize(
                new Dimension(
                        Integer.MAX_VALUE,
                        42
                )
        );

        // =====================================================
        // SHOW PASSWORD
        // =====================================================

        JCheckBox showPassword =
                new JCheckBox("Show password");

        showPassword.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        12
                )
        );

        showPassword.setForeground(
                new Color(148, 163, 184)
        );

        showPassword.setBackground(
                new Color(30, 41, 59)
        );

        showPassword.setFocusPainted(false);

        showPassword.addActionListener(e -> {

            if (showPassword.isSelected()) {

                passwordField.setEchoChar(
                        (char) 0
                );

            } else {

                passwordField.setEchoChar('•');
            }
        });

        // =====================================================
        // LOGIN BUTTON
        // =====================================================

        loginButton =
                new JButton("LOGIN");

        loginButton.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        14
                )
        );

        loginButton.setForeground(
                Color.WHITE
        );

        loginButton.setBackground(
                new Color(14, 165, 233)
        );

        loginButton.setFocusPainted(false);

        loginButton.setBorder(
                BorderFactory.createEmptyBorder(
                        10,
                        15,
                        10,
                        15
                )
        );

        loginButton.setMaximumSize(
                new Dimension(
                        Integer.MAX_VALUE,
                        45
                )
        );

        loginButton.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        loginButton.addActionListener(
                e -> performLogin()
        );

        // =====================================================
        // CLEAR BUTTON
        // =====================================================

        clearButton =
                new JButton("CLEAR");

        clearButton.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        13
                )
        );

        clearButton.setForeground(
                Color.WHITE
        );

        clearButton.setBackground(
                new Color(71, 85, 105)
        );

        clearButton.setFocusPainted(false);

        clearButton.setBorder(
                BorderFactory.createEmptyBorder(
                        10,
                        15,
                        10,
                        15
                )
        );

        clearButton.setMaximumSize(
                new Dimension(
                        Integer.MAX_VALUE,
                        40
                )
        );

        clearButton.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        clearButton.addActionListener(
                e -> clearFields()
        );

        // =====================================================
        // DATABASE STATUS
        // =====================================================

        databaseStatusLabel =
                new JLabel(
                        "● Checking database..."
                );

        databaseStatusLabel.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        12
                )
        );

        databaseStatusLabel.setForeground(
                new Color(148, 163, 184)
        );

        databaseStatusLabel.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        // =====================================================
        // ADD COMPONENTS
        // =====================================================

        panel.add(
                welcomeLabel
        );

        panel.add(
                Box.createVerticalStrut(7)
        );

        panel.add(
                loginLabel
        );

        panel.add(
                Box.createVerticalStrut(35)
        );

        panel.add(
                usernameLabel
        );

        panel.add(
                Box.createVerticalStrut(7)
        );

        panel.add(
                usernameField
        );

        panel.add(
                Box.createVerticalStrut(18)
        );

        panel.add(
                passwordLabel
        );

        panel.add(
                Box.createVerticalStrut(7)
        );

        panel.add(
                passwordField
        );

        panel.add(
                Box.createVerticalStrut(7)
        );

        panel.add(
                showPassword
        );

        panel.add(
                Box.createVerticalStrut(25)
        );

        panel.add(
                loginButton
        );

        panel.add(
                Box.createVerticalStrut(10)
        );

        panel.add(
                clearButton
        );

        panel.add(
                Box.createVerticalStrut(20)
        );

        panel.add(
                databaseStatusLabel
        );

        // ENTER KEY
        getRootPane().setDefaultButton(
                loginButton
        );

        return panel;
    }

    // =========================================================
    // FIELD LABEL
    // =========================================================

    private JLabel createFieldLabel(
            String text
    ) {

        JLabel label =
                new JLabel(text);

        label.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        14
                )
        );

        label.setForeground(
                Color.WHITE
        );

        label.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        return label;
    }

    // =========================================================
    // LOGIN
    // =========================================================

    private void performLogin() {

        String username =
                usernameField.getText().trim();

        String password =
                new String(
                        passwordField.getPassword()
                );

        if (username.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter your username.",
                    "Login Required",
                    JOptionPane.WARNING_MESSAGE
            );

            usernameField.requestFocus();
            return;
        }

        if (password.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter your password.",
                    "Login Required",
                    JOptionPane.WARNING_MESSAGE
            );

            passwordField.requestFocus();
            return;
        }

        // Current project administrator account
        if (username.equals("admin")
                && password.equals("admin123")) {

            JOptionPane.showMessageDialog(
                    this,
                    "Login successful!\nWelcome to DriveHub.",
                    "DriveHub",
                    JOptionPane.INFORMATION_MESSAGE
            );

            dispose();

            new MainFrame().setVisible(true);

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Invalid username or password.",
                    "Login Failed",
                    JOptionPane.ERROR_MESSAGE
            );

            passwordField.setText("");
            passwordField.requestFocus();
        }
    }

    // =========================================================
    // CLEAR
    // =========================================================

    private void clearFields() {

        usernameField.setText("");
        passwordField.setText("");

        usernameField.requestFocus();
    }

    // =========================================================
    // DATABASE CONNECTION
    // =========================================================

    private void checkDatabaseConnection() {

        try (
                Connection connection =
                        Database.getConnection()
        ) {

            if (connection != null) {

                databaseStatusLabel.setText(
                        "●  SQLite Database Connected"
                );

                databaseStatusLabel.setForeground(
                        new Color(
                                74,
                                222,
                                128
                        )
                );
            }

        } catch (SQLException e) {

            databaseStatusLabel.setText(
                    "●  Database Offline"
            );

            databaseStatusLabel.setForeground(
                    new Color(
                            248,
                            113,
                            113
                    )
            );
        }
    }

    // =========================================================
    // MAIN METHOD
    // =========================================================

    public static void main(
            String[] args
    ) {

        SwingUtilities.invokeLater(() -> {

            FlatDarkLaf.setup();

            new LoginFrame().setVisible(true);
        });
    }
}