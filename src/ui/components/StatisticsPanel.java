package ui.components;

import models.ParkingStatistics;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;

public class StatisticsPanel extends JPanel {
    private JPanel availableSpotsCard;
    private JPanel occupiedSpotsCard;
    private JPanel totalSpotsCard;
    private JPanel occupancyRateCard;
    
    private JLabel availableSpotsValue;
    private JLabel occupiedSpotsValue;
    private JLabel totalSpotsValue;
    private JLabel occupancyRateValue;
    
    public StatisticsPanel() {
        setLayout(new FlowLayout(FlowLayout.CENTER, 20, 0));
        setBackground(new Color(245, 245, 245));
        setMaximumSize(new Dimension(800, 150));
        
        initializeComponents();
    }
    
    /**
     * Initializes the statistics display components.
     */
    private void initializeComponents() {
        availableSpotsCard = createStatisticCard("0", "Available Spots", new Color(76, 175, 80)); // Green
        occupiedSpotsCard = createStatisticCard("0", "Occupied Spots", new Color(244, 67, 54)); // Red
        totalSpotsCard = createStatisticCard("0", "Total Spots", new Color(33, 150, 243)); // Blue
        occupancyRateCard = createStatisticCard("0%", "Occupancy Rate", new Color(255, 193, 7)); // Yellow
        
        add(availableSpotsCard);
        add(occupiedSpotsCard);
        add(totalSpotsCard);
        add(occupancyRateCard);
    }
    
    /**
     * Creates a statistic card component.
     * @param value The numerical value to display
     * @param label The descriptive label
     * @param color The color for the value
     * @return A JPanel configured as a statistic card
     */
    private JPanel createStatisticCard(String value, String label, Color color) {
        JPanel cardPanel = new JPanel();
        cardPanel.setLayout(new BoxLayout(cardPanel, BoxLayout.Y_AXIS));
        cardPanel.setBackground(Color.WHITE);
        cardPanel.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(220, 220, 220), 1),
                new EmptyBorder(20, 30, 20, 30)
        ));
        cardPanel.setPreferredSize(new Dimension(180, 100));
        cardPanel.setMaximumSize(new Dimension(180, 100));
        
        JLabel valueLabel = new JLabel(value);
        valueLabel.setFont(new Font("Inter", Font.BOLD, 30));
        valueLabel.setForeground(color);
        valueLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel textLabel = new JLabel(label);
        textLabel.setFont(new Font("Inter", Font.PLAIN, 14));
        textLabel.setForeground(new Color(102, 102, 102));
        textLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        cardPanel.add(valueLabel);
        cardPanel.add(Box.createRigidArea(new Dimension(0, 5)));
        cardPanel.add(textLabel);
        cardPanel.add(Box.createGlue());
        
        // Store reference to value label for updating
        if (label.equals("Available Spots")) {
            availableSpotsValue = valueLabel;
        } else if (label.equals("Occupied Spots")) {
            occupiedSpotsValue = valueLabel;
        } else if (label.equals("Total Spots")) {
            totalSpotsValue = valueLabel;
        } else if (label.equals("Occupancy Rate")) {
            occupancyRateValue = valueLabel;
        }
        
        return cardPanel;
    }
    
    /**
     * Updates the statistics display with new data.
     * @param statistics The parking statistics to display
     */
    public void updateStatistics(ParkingStatistics statistics) {
        if (availableSpotsValue != null) {
            availableSpotsValue.setText(String.valueOf(statistics.getAvailableSpots()));
        }
        if (occupiedSpotsValue != null) {
            occupiedSpotsValue.setText(String.valueOf(statistics.getOccupiedSpots()));
        }
        if (totalSpotsValue != null) {
            totalSpotsValue.setText(String.valueOf(statistics.getTotalSpots()));
        }
        if (occupancyRateValue != null) {
            occupancyRateValue.setText(String.format("%.1f%%", statistics.getOccupancyRate()));
        }
        
        repaint();
    }
    
    /**
     * Gets the available spots count.
     * @return The available spots count
     */
    public int getAvailableSpots() {
        try {
            return Integer.parseInt(availableSpotsValue.getText());
        } catch (NumberFormatException e) {
            return 0;
        }
    }
    
    /**
     * Gets the occupied spots count.
     * @return The occupied spots count
     */
    public int getOccupiedSpots() {
        try {
            return Integer.parseInt(occupiedSpotsValue.getText());
        } catch (NumberFormatException e) {
            return 0;
        }
    }
    
    /**
     * Gets the total spots count.
     * @return The total spots count
     */
    public int getTotalSpots() {
        try {
            return Integer.parseInt(totalSpotsValue.getText());
        } catch (NumberFormatException e) {
            return 0;
        }
    }
} 