package ui;

import interfaces.ParkingManager;
import interfaces.ParkingSpot;
import models.ParkingStatistics;
import services.ParkingManagementService;
import ui.components.ParkingSpotButton;
import ui.components.StatisticsPanel;
import ui.components.NumericTextField;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class ParkingManagementSystemUI extends JFrame {
    
    // Service layer - handles business logic
    private final ParkingManager parkingManager;
    
    // UI Components
    private StatisticsPanel statisticsPanel;
    private NumericTextField licensePlateField;
    private JLabel statusMessageLabel;
    
    // Parking spot buttons
    private List<ParkingSpotButton> parkingSpotButtons;
    private ParkingSpotButton selectedParkingSpotButton = null;
    
    // Colors for status messages
    private final Color SUCCESS_COLOR = new Color(76, 175, 80); // Green
    private final Color ERROR_COLOR = new Color(244, 67, 54); // Red
    private final Color INFO_COLOR = new Color(150, 150, 150); // Gray
    
    public ParkingManagementSystemUI() {
        // Initialize the parking management service
        this.parkingManager = new ParkingManagementService(4, 20); // 4 floors, 20 spots per floor
        
        // Set up the main frame
        setupMainFrame();
        
        // Create the main content panel
        JPanel mainContentPanel = createMainContentPanel();
        add(new JScrollPane(mainContentPanel), BorderLayout.CENTER);
        
        // Initialize UI components
        initializeComponents();
        
        // Build the UI
        buildUI(mainContentPanel);
        
        // Update initial statistics
        updateStatistics();
    }
    
    /**
     * Sets up the main frame properties.
     */
    private void setupMainFrame() {
        setTitle("Parking Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 800);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        
        // Set default fonts
        UIManager.put("Label.font", new Font("Inter", Font.PLAIN, 14));
        UIManager.put("Button.font", new Font("Inter", Font.BOLD, 12));
        UIManager.put("TextField.font", new Font("Inter", Font.PLAIN, 14));
    }
    
    /**
     * Creates the main content panel.
     * @return The main content panel
     */
    private JPanel createMainContentPanel() {
        JPanel mainContentPanel = new JPanel();
        mainContentPanel.setLayout(new BoxLayout(mainContentPanel, BoxLayout.Y_AXIS));
        mainContentPanel.setBackground(new Color(245, 245, 245));
        mainContentPanel.setBorder(new EmptyBorder(20, 20, 20, 20));
        return mainContentPanel;
    }
    
    /**
     * Initializes UI components.
     */
    private void initializeComponents() {
        parkingSpotButtons = new ArrayList<>();
        statisticsPanel = new StatisticsPanel();
    }
    
    /**
     * Builds the complete UI structure.
     * @param mainContentPanel The main content panel to add components to
     */
    private void buildUI(JPanel mainContentPanel) {
        // Add header
        mainContentPanel.add(createHeaderPanel());
        mainContentPanel.add(Box.createRigidArea(new Dimension(0, 30)));
        
        // Add statistics panel
        mainContentPanel.add(statisticsPanel);
        mainContentPanel.add(Box.createRigidArea(new Dimension(0, 30)));
        
        // Add vehicle management panel
        mainContentPanel.add(createVehicleManagementPanel());
        mainContentPanel.add(Box.createRigidArea(new Dimension(0, 30)));
        
        // Add parking layout panel
        mainContentPanel.add(createParkingLayoutPanel());
    }
    
    /**
     * Creates the header panel.
     * @return The header panel
     */
    private JPanel createHeaderPanel() {
        JPanel headerPanel = new JPanel();
        headerPanel.setLayout(new BoxLayout(headerPanel, BoxLayout.Y_AXIS));
        headerPanel.setBackground(new Color(245, 245, 245));
        headerPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel titleLabel = new JLabel("PARKING MANAGEMENT SYSTEM");
        titleLabel.setFont(new Font("Inter", Font.BOLD, 30));
        titleLabel.setForeground(new Color(51, 51, 51));
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel subtitleLabel = new JLabel("Monitor parking availability and manage vehicles across all floors with ease.");
        subtitleLabel.setFont(new Font("Inter", Font.PLAIN, 16));
        subtitleLabel.setForeground(new Color(102, 102, 102));
        subtitleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        headerPanel.add(titleLabel);
        headerPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        headerPanel.add(subtitleLabel);
        headerPanel.add(Box.createRigidArea(new Dimension(0, 30)));
        
        return headerPanel;
    }
    
    /**
     * Creates the vehicle management panel.
     * @return The vehicle management panel
     */
    private JPanel createVehicleManagementPanel() {
        JPanel vehicleManagementPanel = new JPanel();
        vehicleManagementPanel.setLayout(new BoxLayout(vehicleManagementPanel, BoxLayout.Y_AXIS));
        vehicleManagementPanel.setBackground(Color.WHITE);
        vehicleManagementPanel.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(220, 220, 220), 1),
                new EmptyBorder(20, 20, 20, 20)
        ));
        vehicleManagementPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        vehicleManagementPanel.setMaximumSize(new Dimension(900, 200));
        
        JLabel vmTitle = new JLabel("Vehicle Management");
        vmTitle.setFont(new Font("Inter", Font.BOLD, 18));
        vmTitle.setForeground(new Color(51, 51, 51));
        vmTitle.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JPanel licensePlatePanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        licensePlatePanel.setBackground(Color.WHITE);
        licensePlatePanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JLabel lpLabel = new JLabel("License Plate Number (6 digits)");
        lpLabel.setFont(new Font("Inter", Font.PLAIN, 14));
        lpLabel.setBorder(new EmptyBorder(0, 0, 0, 10));
        
        licensePlateField = new NumericTextField();
        
        licensePlatePanel.add(lpLabel);
        licensePlatePanel.add(licensePlateField);
        
        JPanel buttonRowPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        buttonRowPanel.setBackground(Color.WHITE);
        buttonRowPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JButton parkButton = createStyledButton("Park", new Color(76, 175, 80));
        JButton unparkButton = createStyledButton("Unpark", new Color(244, 67, 54));
        
        parkButton.addActionListener(e -> parkVehicle());
        unparkButton.addActionListener(e -> unparkVehicle());
        
        buttonRowPanel.add(parkButton);
        buttonRowPanel.add(unparkButton);
        
        statusMessageLabel = new JLabel("First select a parking spot from the grid below");
        statusMessageLabel.setFont(new Font("Inter", Font.PLAIN, 12));
        statusMessageLabel.setForeground(INFO_COLOR);
        statusMessageLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        vehicleManagementPanel.add(vmTitle);
        vehicleManagementPanel.add(Box.createRigidArea(new Dimension(0, 15)));
        vehicleManagementPanel.add(licensePlatePanel);
        vehicleManagementPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        vehicleManagementPanel.add(buttonRowPanel);
        vehicleManagementPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        vehicleManagementPanel.add(statusMessageLabel);
        
        return vehicleManagementPanel;
    }
    
    /**
     * Creates the parking layout panel.
     * @return The parking layout panel
     */
    private JPanel createParkingLayoutPanel() {
        JPanel parkingLayoutPanel = new JPanel();
        parkingLayoutPanel.setLayout(new BoxLayout(parkingLayoutPanel, BoxLayout.Y_AXIS));
        parkingLayoutPanel.setBackground(Color.WHITE);
        parkingLayoutPanel.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(220, 220, 220), 1),
                new EmptyBorder(20, 20, 20, 20)
        ));
        parkingLayoutPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        parkingLayoutPanel.setMaximumSize(new Dimension(900, Short.MAX_VALUE));
        
        JLabel plTitle = new JLabel("Parking Layout - 4 Floors");
        plTitle.setFont(new Font("Inter", Font.BOLD, 18));
        plTitle.setForeground(new Color(51, 51, 51));
        plTitle.setAlignmentX(Component.LEFT_ALIGNMENT);
        parkingLayoutPanel.add(plTitle);
        parkingLayoutPanel.add(Box.createRigidArea(new Dimension(0, 15)));
        
        // Create floor panels
        Map<Integer, List<ParkingSpot>> allFloors = parkingManager.getAllParkingFloors();
        for (int floor = 1; floor <= 4; floor++) {
            parkingLayoutPanel.add(createFloorPanel("Floor " + floor, allFloors.get(floor)));
            if (floor < 4) {
                parkingLayoutPanel.add(Box.createRigidArea(new Dimension(0, 20)));
            }
        }
        
        return parkingLayoutPanel;
    }
    
    /**
     * Creates a panel for a single floor with parking spots.
     * @param floorName The name of the floor
     * @param parkingSpots The list of parking spots on this floor
     * @return A JPanel representing a floor
     */
    private JPanel createFloorPanel(String floorName, List<ParkingSpot> parkingSpots) {
        JPanel floorPanel = new JPanel();
        floorPanel.setLayout(new BoxLayout(floorPanel, BoxLayout.Y_AXIS));
        floorPanel.setBackground(Color.WHITE);
        floorPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JLabel floorLabel = new JLabel(floorName);
        floorLabel.setFont(new Font("Inter", Font.BOLD, 16));
        floorLabel.setForeground(new Color(51, 51, 51));
        floorLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        floorPanel.add(floorLabel);
        floorPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        
        JPanel spotsGridPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 5));
        spotsGridPanel.setBackground(Color.WHITE);
        spotsGridPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        for (ParkingSpot parkingSpot : parkingSpots) {
            ParkingSpotButton spotButton = new ParkingSpotButton(parkingSpot);
            spotButton.addActionListener(e -> onParkingSpotClick(spotButton));
            parkingSpotButtons.add(spotButton);
            spotsGridPanel.add(spotButton);
        }
        
        floorPanel.add(spotsGridPanel);
        return floorPanel;
    }
    
    /**
     * Creates a styled button.
     * @param text The button text
     * @param bgColor The background color
     * @return A styled JButton
     */
    private JButton createStyledButton(String text, Color bgColor) {
        JButton button = new JButton(text);
        button.setBackground(bgColor);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(8, 15, 8, 15));
        button.setFont(new Font("Inter", Font.BOLD, 14));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.putClientProperty("JButton.buttonType", "roundRect");
        button.setOpaque(true);
        return button;
    }
    
    /**
     * Handles parking spot button clicks.
     * @param clickedButton The clicked parking spot button
     */
    private void onParkingSpotClick(ParkingSpotButton clickedButton) {
        // Reset previous selection
        if (selectedParkingSpotButton != null) {
            selectedParkingSpotButton.setUnselected();
        }
        
        // Set new selection
        selectedParkingSpotButton = clickedButton;
        selectedParkingSpotButton.setSelected();
        
        String spotType = clickedButton.isHandicapSpot() ? "Handicap Spot " : "Spot ";
        statusMessageLabel.setText("Selected " + spotType + clickedButton.getSpotId() + 
                " on " + "Floor " + clickedButton.getFloorNumber() + 
                ". Enter 6-digit license plate to Park/Unpark.");
        statusMessageLabel.setForeground(INFO_COLOR);
    }
    
    /**
     * Handles vehicle parking logic.
     */
    private void parkVehicle() {
        if (selectedParkingSpotButton == null) {
            showStatusMessage("Please select a parking spot first!", ERROR_COLOR);
            return;
        }
        
        String licensePlate = licensePlateField.getNumericValue();
        if (!licensePlateField.isValidInput()) {
            showStatusMessage("Please enter a valid 6-digit license plate number!", ERROR_COLOR);
            return;
        }
        
        // Check if the selected spot is already occupied
        if (selectedParkingSpotButton.isOccupied()) {
            showStatusMessage("Spot " + selectedParkingSpotButton.getSpotId() + 
                    " on Floor " + selectedParkingSpotButton.getFloorNumber() + 
                    " is already occupied!", ERROR_COLOR);
            return;
        }
        
        boolean success = parkingManager.parkVehicle(
                selectedParkingSpotButton.getFloorNumber(),
                selectedParkingSpotButton.getSpotId(),
                licensePlate  // Fixed: removed .getLicensePlate() - licensePlate is already a String
        );
        
        if (success) {
            selectedParkingSpotButton.updateAppearance();
            updateStatistics();
            showStatusMessage("Vehicle with plate " + licensePlate + " parked at " +
                    selectedParkingSpotButton.getSpotId() + " on Floor " +
                    selectedParkingSpotButton.getFloorNumber() + ".", SUCCESS_COLOR);
            licensePlateField.clear();
            selectedParkingSpotButton.setUnselected();
            selectedParkingSpotButton = null;
        } else {
            showStatusMessage("Failed to park vehicle. Please try again.", ERROR_COLOR);
        }
    }
    
    /**
     * Handles vehicle unparking logic.
     */
    private void unparkVehicle() {
        if (selectedParkingSpotButton == null) {
            showStatusMessage("Please select a parking spot first!", ERROR_COLOR);
            return;
        }
        
        // Check if the selected spot is available (not occupied)
        if (!selectedParkingSpotButton.isOccupied()) {
            showStatusMessage("Spot " + selectedParkingSpotButton.getSpotId() +
                    " on Floor " + selectedParkingSpotButton.getFloorNumber() +
                    " is already available!", ERROR_COLOR);
            return;
        }
        
        String removedLicensePlate = parkingManager.unparkVehicle(
                selectedParkingSpotButton.getFloorNumber(),
                selectedParkingSpotButton.getSpotId()
        );
        
        if (removedLicensePlate != null) {
            selectedParkingSpotButton.updateAppearance();
            updateStatistics();
            showStatusMessage("Vehicle unparked from " + selectedParkingSpotButton.getSpotId() +
                    " on Floor " + selectedParkingSpotButton.getFloorNumber() + ".", SUCCESS_COLOR);
            licensePlateField.clear();
            selectedParkingSpotButton.setUnselected();
            selectedParkingSpotButton = null;
        } else {
            showStatusMessage("Failed to unpark vehicle. Please try again.", ERROR_COLOR);
        }
    }
    
    /**
     * Shows a status message with the specified color.
     * @param message The message to display
     * @param color The color for the message
     */
    private void showStatusMessage(String message, Color color) {
        statusMessageLabel.setText(message);
        statusMessageLabel.setForeground(color);
    }
    
    /**
     * Updates the statistics display.
     */
    private void updateStatistics() {
        ParkingStatistics statistics = parkingManager.getStatistics();
        statisticsPanel.updateStatistics(statistics);
    }
    
    /**
     * Main method to launch the application.
     * @param args Command line arguments
     */
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        SwingUtilities.invokeLater(() -> {
            new ParkingManagementSystemUI().setVisible(true);
        });
    }
} 