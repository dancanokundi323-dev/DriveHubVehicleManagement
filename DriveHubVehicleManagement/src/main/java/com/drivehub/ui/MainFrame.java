package com.drivehub.ui;

import com.drivehub.service.FleetManager;
import com.drivehub.util.Database;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.Connection;
import java.sql.SQLException;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class MainFrame extends JFrame {

    private final FleetManager fleetManager;

    private JLabel vehicleCountLabel;
    private JLabel availableVehicleLabel;
    private JLabel driverCountLabel;
    private JLabel bookingCountLabel;
    private JLabel maintenanceCountLabel;
    private JLabel maintenanceCostLabel;

    private JLabel availableStatusLabel;
    private JLabel bookedStatusLabel;
    private JLabel maintenanceStatusLabel;

    private JLabel pendingBookingLabel;
    private JLabel activityLabel;
    private JLabel databaseStatusLabel;

    // Main theme colours
    private static final Color BACKGROUND = new Color(11, 18, 32);
    private static final Color SIDEBAR = new Color(8, 15, 29);
    private static final Color SURFACE = new Color(17, 28, 48);
    private static final Color BORDER = new Color(35, 50, 73);
    private static final Color CYAN = new Color(56, 189, 248);
    private static final Color TEXT = new Color(226, 237, 249);
    private static final Color MUTED = new Color(148, 163, 184);

    public MainFrame() {
        fleetManager = new FleetManager();

        setTitle("DriveHub Vehicle Management System");
        setSize(1350, 800);
        setMinimumSize(new Dimension(1100, 700));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        createDashboard();
        refreshDashboard();
    }

    // =====================================================
    // MAIN DASHBOARD
    // =====================================================
    private void createDashboard() {
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(BACKGROUND);

        JPanel sidebar = createSidebar();

        JPanel contentPanel = new JPanel(new BorderLayout());
        contentPanel.setBackground(BACKGROUND);

        contentPanel.add(createTopBar(), BorderLayout.NORTH);
        contentPanel.add(createDashboardContent(), BorderLayout.CENTER);

        mainPanel.add(sidebar, BorderLayout.WEST);
        mainPanel.add(contentPanel, BorderLayout.CENTER);

        setContentPane(mainPanel);
    }

    // =====================================================
    // SIDEBAR
    // =====================================================
    private JPanel createSidebar() {
        JPanel sidebar = new JPanel();
        sidebar.setPreferredSize(new Dimension(245, 0));
        sidebar.setBackground(SIDEBAR);
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBorder(new EmptyBorder(25, 15, 20, 15));

        JLabel logo = new JLabel("DRIVEHUB");
        logo.setFont(new Font("Segoe UI", Font.BOLD, 29));
        logo.setForeground(CYAN);
        logo.setAlignmentX(Component.CENTER_ALIGNMENT);

        sidebar.add(logo);
        sidebar.add(Box.createVerticalStrut(7));

        JLabel systemLabel = new JLabel("VEHICLE MANAGEMENT SYSTEM");
        systemLabel.setFont(new Font("Segoe UI", Font.PLAIN, 10));
        systemLabel.setForeground(MUTED);
        systemLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        sidebar.add(systemLabel);
        sidebar.add(Box.createVerticalStrut(40));

        // Navigation buttons
        JButton dashboardButton = createSidebarButton("▦   Dashboard");
        JButton vehiclesButton = createSidebarButton("🚘   Vehicles");
        JButton driversButton = createSidebarButton("♙   Drivers");
        JButton bookingsButton = createSidebarButton("▤   Bookings");
        JButton maintenanceButton = createSidebarButton("⚙   Maintenance");
        JButton reportsButton = createSidebarButton("▥   Reports");

        // Preserve existing navigation connections
        dashboardButton.addActionListener(e -> refreshDashboard());
        vehiclesButton.addActionListener(e -> new VehicleFrame(fleetManager).setVisible(true));
        driversButton.addActionListener(e -> new DriverFrame(fleetManager).setVisible(true));
        bookingsButton.addActionListener(e -> new BookingFrame(fleetManager).setVisible(true));
        maintenanceButton.addActionListener(e -> new MaintenanceFrame(fleetManager).setVisible(true));
        reportsButton.addActionListener(e -> new ReportsFrame(fleetManager).setVisible(true));

        sidebar.add(dashboardButton);
        sidebar.add(Box.createVerticalStrut(9));
        sidebar.add(vehiclesButton);
        sidebar.add(Box.createVerticalStrut(9));
        sidebar.add(driversButton);
        sidebar.add(Box.createVerticalStrut(9));
        sidebar.add(bookingsButton);
        sidebar.add(Box.createVerticalStrut(9));
        sidebar.add(maintenanceButton);
        sidebar.add(Box.createVerticalStrut(9));
        sidebar.add(reportsButton);

        sidebar.add(Box.createVerticalGlue());

        // Database connection status
        databaseStatusLabel = new JLabel("●  Database Connected");
        databaseStatusLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
        databaseStatusLabel.setForeground(new Color(74, 222, 128));
        databaseStatusLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        sidebar.add(databaseStatusLabel);
        sidebar.add(Box.createVerticalStrut(7));

        JLabel sqliteLabel = new JLabel("SQLite Database");
        sqliteLabel.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        sqliteLabel.setForeground(MUTED);
        sqliteLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        sidebar.add(sqliteLabel);
        sidebar.add(Box.createVerticalStrut(18));

        // Exit button
        JButton exitButton = createSidebarButton("✕   Exit System");
        exitButton.setForeground(new Color(248, 113, 113));

        exitButton.addActionListener(e -> {
            int answer = JOptionPane.showConfirmDialog(
                    this,
                    "Are you sure you want to exit DriveHub?",
                    "Exit System",
                    JOptionPane.YES_NO_OPTION
            );
            if (answer == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        });

        sidebar.add(exitButton);

        return sidebar;
    }

    // =====================================================
    // TOP BAR
    // =====================================================
    private JPanel createTopBar() {
        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setBackground(SURFACE);
        topBar.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createMatteBorder(0, 0, 1, 0, BORDER),
                        new EmptyBorder(20, 28, 20, 28)
                )
        );

        JPanel titlePanel = new JPanel();
        titlePanel.setOpaque(false);
        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));

        JLabel pageTitle = new JLabel("Dashboard");
        pageTitle.setFont(new Font("Segoe UI", Font.BOLD, 27));
        pageTitle.setForeground(TEXT);

        JLabel subtitle = new JLabel("Vehicle fleet overview and system performance");
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        subtitle.setForeground(MUTED);

        titlePanel.add(pageTitle);
        titlePanel.add(Box.createVerticalStrut(4));
        titlePanel.add(subtitle);

        JLabel userLabel = new JLabel("ADMINISTRATOR");
        userLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
        userLabel.setForeground(CYAN);

        topBar.add(titlePanel, BorderLayout.WEST);
        topBar.add(userLabel, BorderLayout.EAST);

        return topBar;
    }

    // =====================================================
    // DASHBOARD CONTENT
    // =====================================================
    private JPanel createDashboardContent() {
        JPanel content = new JPanel(new BorderLayout(18, 18));
        content.setBackground(BACKGROUND);
        content.setBorder(new EmptyBorder(22, 25, 22, 25));

        // Statistics cards
        JPanel cardsPanel = new JPanel(new GridLayout(2, 3, 15, 15));
        cardsPanel.setOpaque(false);

        vehicleCountLabel = createValueLabel();
        availableVehicleLabel = createValueLabel();
        driverCountLabel = createValueLabel();
        bookingCountLabel = createValueLabel();
        maintenanceCountLabel = createValueLabel();
        maintenanceCostLabel = createValueLabel();

        cardsPanel.add(createCard("TOTAL VEHICLES", vehicleCountLabel, new Color(14, 165, 233)));
        cardsPanel.add(createCard("AVAILABLE VEHICLES", availableVehicleLabel, new Color(34, 197, 94)));
        cardsPanel.add(createCard("TOTAL DRIVERS", driverCountLabel, new Color(139, 92, 246)));
        cardsPanel.add(createCard("TOTAL BOOKINGS", bookingCountLabel, new Color(245, 158, 11)));
        cardsPanel.add(createCard("MAINTENANCE RECORDS", maintenanceCountLabel, new Color(239, 68, 68)));
        cardsPanel.add(createCard("MAINTENANCE COST", maintenanceCostLabel, new Color(20, 184, 166)));

        content.add(cardsPanel, BorderLayout.NORTH);

        // Lower dashboard
        JPanel lowerPanel = new JPanel(new GridLayout(1, 2, 15, 0));
        lowerPanel.setOpaque(false);

        lowerPanel.add(createFleetStatusPanel());
        lowerPanel.add(createActivityPanel());

        content.add(lowerPanel, BorderLayout.CENTER);

        return content;
    }

    // =====================================================
    // VALUE LABEL
    // =====================================================
    private JLabel createValueLabel() {
        JLabel label = new JLabel("0");
        label.setFont(new Font("Segoe UI", Font.BOLD, 31));
        label.setForeground(TEXT);
        return label;
    }

    // =====================================================
    // ANIMATED DASHBOARD CARD
    // =====================================================
    private JPanel createCard(String title, JLabel valueLabel, Color accent) {
        JPanel card = new RoundedPanel(SURFACE);
        card.setLayout(new BorderLayout(14, 0));
        card.setBorder(new EmptyBorder(18, 18, 18, 18));

        JPanel accentPanel = new JPanel();
        accentPanel.setBackground(accent);
        accentPanel.setPreferredSize(new Dimension(5, 0));

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 11));
        titleLabel.setForeground(MUTED);

        JPanel textPanel = new JPanel();
        textPanel.setOpaque(false);
        textPanel.setLayout(new BoxLayout(textPanel, BoxLayout.Y_AXIS));

        textPanel.add(titleLabel);
        textPanel.add(Box.createVerticalStrut(12));
        textPanel.add(valueLabel);

        card.add(accentPanel, BorderLayout.WEST);
        card.add(textPanel, BorderLayout.CENTER);

        // Subtle hover effect
        card.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                ((RoundedPanel) card).setHovered(true);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                ((RoundedPanel) card).setHovered(false);
            }
        });

        return card;
    }

    // =====================================================
    // FLEET STATUS PANEL
    // =====================================================
    private JPanel createFleetStatusPanel() {
        JPanel panel = createWhitePanel();
        panel.setLayout(new BorderLayout(0, 20));

        JLabel title = createSectionTitle("Fleet Status");
        panel.add(title, BorderLayout.NORTH);

        JPanel statusPanel = new JPanel(new GridLayout(3, 1, 0, 18));
        statusPanel.setOpaque(false);

        availableStatusLabel = createStatusLabel("Available Vehicles", new Color(74, 222, 128));
        bookedStatusLabel = createStatusLabel("Booked Vehicles", new Color(251, 191, 36));
        maintenanceStatusLabel = createStatusLabel("Vehicles Under Maintenance", new Color(248, 113, 113));

        statusPanel.add(availableStatusLabel);
        statusPanel.add(bookedStatusLabel);
        statusPanel.add(maintenanceStatusLabel);

        panel.add(statusPanel, BorderLayout.CENTER);

        return panel;
    }

    // =====================================================
    // STATUS LABEL
    // =====================================================
    private JLabel createStatusLabel(String title, Color color) {
        JLabel label = new JLabel("●  " + title + ": 0");
        label.setFont(new Font("Segoe UI", Font.BOLD, 14));
        label.setForeground(color);
        return label;
    }

    // =====================================================
    // ACTIVITY PANEL
    // =====================================================
    private JPanel createActivityPanel() {
        JPanel panel = createWhitePanel();
        panel.setLayout(new BorderLayout());

        JLabel title = createSectionTitle("System Activity");
        panel.add(title, BorderLayout.NORTH);

        JPanel activityPanel = new JPanel();
        activityPanel.setOpaque(false);
        activityPanel.setLayout(new BoxLayout(activityPanel, BoxLayout.Y_AXIS));
        activityPanel.setBorder(new EmptyBorder(25, 5, 5, 5));

        // Booking information
        pendingBookingLabel = new JLabel("Pending bookings: 0");
        pendingBookingLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        pendingBookingLabel.setForeground(new Color(251, 191, 36));

        activityPanel.add(pendingBookingLabel);
        activityPanel.add(Box.createVerticalStrut(20));

        // Last activity
        activityLabel = new JLabel("Last activity: None");
        activityLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        activityLabel.setForeground(TEXT);

        activityPanel.add(activityLabel);
        activityPanel.add(Box.createVerticalStrut(30));

        JLabel quickLabel = new JLabel("QUICK ACTIONS");
        quickLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
        quickLabel.setForeground(MUTED);

        activityPanel.add(quickLabel);
        activityPanel.add(Box.createVerticalStrut(12));

        // Quick action buttons
        JPanel quickPanel = new JPanel(new GridLayout(1, 3, 8, 0));
        quickPanel.setOpaque(false);

        JButton vehicleButton = createQuickButton("Vehicles");
        JButton bookingButton = createQuickButton("Bookings");
        JButton reportButton = createQuickButton("Reports");

        vehicleButton.addActionListener(e -> new VehicleFrame(fleetManager).setVisible(true));
        bookingButton.addActionListener(e -> new BookingFrame(fleetManager).setVisible(true));
        reportButton.addActionListener(e -> new ReportsFrame(fleetManager).setVisible(true));

        quickPanel.add(vehicleButton);
        quickPanel.add(bookingButton);
        quickPanel.add(reportButton);

        activityPanel.add(quickPanel);
        activityPanel.add(Box.createVerticalStrut(20));

        // Refresh button
        JButton refreshButton = new JButton("⟳   Refresh Dashboard");
        refreshButton.setFont(new Font("Segoe UI", Font.BOLD, 12));
        refreshButton.setForeground(Color.WHITE);
        refreshButton.setBackground(new Color(14, 165, 233));
        refreshButton.setFocusPainted(false);
        refreshButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        refreshButton.setBorder(new EmptyBorder(11, 15, 11, 15));
        refreshButton.setAlignmentX(Component.LEFT_ALIGNMENT);

        refreshButton.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                refreshButton.setBackground(new Color(2, 132, 199));
            }

            @Override
            public void mouseExited(MouseEvent e) {
                refreshButton.setBackground(new Color(14, 165, 233));
            }
        });

        refreshButton.addActionListener(e -> refreshDashboard());

        activityPanel.add(refreshButton);

        panel.add(activityPanel, BorderLayout.CENTER);

        return panel;
    }

    // =====================================================
    // SECTION TITLE
    // =====================================================
    private JLabel createSectionTitle(String text) {
        JLabel title = new JLabel(text);
        title.setFont(new Font("Segoe UI", Font.BOLD, 19));
        title.setForeground(TEXT);
        return title;
    }

    // =====================================================
    // QUICK ACTION BUTTON
    // =====================================================
    private JButton createQuickButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 11));
        button.setForeground(TEXT);
        button.setBackground(new Color(35, 50, 73));
        button.setFocusPainted(false);
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        button.setBorder(new EmptyBorder(10, 8, 10, 8));

        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                button.setBackground(new Color(14, 116, 144));
            }

            @Override
            public void mouseExited(MouseEvent e) {
                button.setBackground(new Color(35, 50, 73));
            }
        });

        return button;
    }

    // =====================================================
    // WHITE / CONTENT PANEL
    // =====================================================
    private JPanel createWhitePanel() {
        JPanel panel = new RoundedPanel(SURFACE);
        panel.setBorder(new EmptyBorder(22, 22, 22, 22));
        return panel;
    }

    // =====================================================
    // SIDEBAR BUTTON
    // =====================================================
    private JButton createSidebarButton(String text) {
        JButton button = new JButton(text);
        button.setMaximumSize(new Dimension(Integer.MAX_VALUE, 46));
        button.setPreferredSize(new Dimension(210, 46));
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        button.setHorizontalAlignment(SwingConstants.LEFT);
        button.setBorder(new EmptyBorder(10, 18, 10, 10));
        button.setFocusPainted(false);
        button.setForeground(new Color(203, 213, 225));
        button.setBackground(SIDEBAR);
        button.setFont(new Font("Segoe UI", Font.BOLD, 13));
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                button.setBackground(new Color(25, 43, 68));
                button.setForeground(CYAN);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                button.setBackground(SIDEBAR);
                button.setForeground(new Color(203, 213, 225));
            }
        });

        return button;
    }

    // =====================================================
    // ANIMATED NUMBER COUNTER
    // =====================================================
    private void animateCount(JLabel label, int target) {
        if (target < 0) {
            target = 0;
        }

        final int finalTarget = target;
        final int totalFrames = 25;
        final int[] frame = {0};

        Timer timer = new Timer(18, null);

        timer.addActionListener(e -> {
            frame[0]++;
            int value = (int) Math.round(finalTarget * (frame[0] / (double) totalFrames));
            label.setText(String.valueOf(value));

            if (frame[0] >= totalFrames) {
                label.setText(String.valueOf(finalTarget));
                timer.stop();
            }
        });

        timer.start();
    }

    // =====================================================
    // REFRESH DASHBOARD
    // =====================================================
    private void refreshDashboard() {
        fleetManager.refresh();

        int vehicleCount = fleetManager.getVehicleCount();
        int availableCount = fleetManager.countVehiclesByStatus("Available");
        int driverCount = fleetManager.getDriverCount();
        int bookingCount = fleetManager.getBookingCount();
        int maintenanceCount = fleetManager.getMaintenanceCount();
        double maintenanceCost = fleetManager.getTotalMaintenanceCost();

        // Animate dashboard statistics
        animateCount(vehicleCountLabel, vehicleCount);
        animateCount(availableVehicleLabel, availableCount);
        animateCount(driverCountLabel, driverCount);
        animateCount(bookingCountLabel, bookingCount);
        animateCount(maintenanceCountLabel, maintenanceCount);

        maintenanceCostLabel.setText(String.format("KSh %,.0f", maintenanceCost));

        // Vehicle status counts
        int bookedCount = fleetManager.countVehiclesByStatus("Booked");
        int maintenanceVehicleCount = fleetManager.countVehiclesByStatus("Maintenance");

        availableStatusLabel.setText("●  Available Vehicles: " + availableCount);
        bookedStatusLabel.setText("●  Booked Vehicles: " + bookedCount);
        maintenanceStatusLabel.setText("●  Vehicles Under Maintenance: " + maintenanceVehicleCount);

        // Booking information
        int pendingBookings = fleetManager.countBookingsByStatus("Pending");
        int completedBookings = fleetManager.countBookingsByStatus("Completed");

        pendingBookingLabel.setText(
                "<html>"
                + "Pending bookings: " + pendingBookings
                + "<br><br>"
                + "Completed bookings: " + completedBookings
                + "</html>"
        );

        // Last system activity
        String lastAction = fleetManager.getLastAction();

        if (lastAction == null) {
            activityLabel.setText(
                    "<html><b>System Activity</b><br>"
                    + "No recent activity.</html>"
            );
        } else {
            activityLabel.setText(
                    "<html><b>System Activity</b><br>"
                    + lastAction
                    + "</html>"
            );
        }

        checkDatabaseConnection();

        revalidate();
        repaint();
    }

    // =====================================================
    // DATABASE STATUS
    // =====================================================
    private void checkDatabaseConnection() {
        try (Connection connection = Database.getConnection()) {
            if (connection != null) {
                databaseStatusLabel.setText("●  Database Connected");
                databaseStatusLabel.setForeground(new Color(74, 222, 128));
            }
        } catch (SQLException e) {
            databaseStatusLabel.setText("●  Database Offline");
            databaseStatusLabel.setForeground(new Color(248, 113, 113));
        }
    }

    // =====================================================
    // ROUNDED PANEL WITH HOVER EFFECT
    // =====================================================
    private static class RoundedPanel extends JPanel {

        private final Color panelColor;
        private boolean hovered = false;

        public RoundedPanel(Color color) {
            panelColor = color;
            setOpaque(false);
        }

        public void setHovered(boolean hovered) {
            this.hovered = hovered;
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON
            );

            // Soft shadow
            g2.setColor(new Color(0, 0, 0, 35));
            g2.fillRoundRect(3, 4, getWidth() - 7, getHeight() - 7, 18, 18);

            // Main card background
            g2.setColor(hovered ? new Color(23, 39, 64) : panelColor);
            g2.fillRoundRect(0, 0, getWidth() - 7, getHeight() - 7, 18, 18);

            // Card border
            g2.setColor(hovered ? CYAN : BORDER);
            g2.setStroke(new BasicStroke(hovered ? 1.5f : 1f));
            g2.drawRoundRect(0, 0, getWidth() - 8, getHeight() - 8, 18, 18);

            g2.dispose();
            super.paintComponent(g);
        }
    }

    // =====================================================
    // MAIN METHOD
    // =====================================================
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Database.testConnection();
            new MainFrame().setVisible(true);
        });
    }
}