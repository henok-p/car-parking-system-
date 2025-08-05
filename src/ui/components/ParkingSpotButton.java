package ui.components;

import interfaces.ParkingSpot;
import enums.ParkingSpotStatus;

import javax.swing.*;
import java.awt.*;

public class ParkingSpotButton extends JButton {
    private final ParkingSpot parkingSpot;
    private final Color availableColor = new Color(76, 175, 80); // Green
    private final Color occupiedColor = new Color(220, 53, 69); // Darker Red for better visibility
    private final Color selectedColor = new Color(33, 150, 243); // Blue
    private final Color handicapColor = new Color(255, 193, 7); // Yellow for handicap spots
    private final Color handicapOccupiedColor = new Color(255, 152, 0); // Orange for occupied handicap spots
    
    public ParkingSpotButton(ParkingSpot parkingSpot) {
        super(parkingSpot.getSpotId());
        this.parkingSpot = parkingSpot;
        initializeButton();
    }
    
    /**
     * Initializes the button appearance and properties.
     */
    private void initializeButton() {
        setPreferredSize(new Dimension(40, 40));
        setMinimumSize(new Dimension(40, 40));
        setMaximumSize(new Dimension(40, 40));
        setFocusPainted(false);
        setForeground(Color.WHITE);
        setFont(new Font("Inter", Font.BOLD, 12));
        setCursor(new Cursor(Cursor.HAND_CURSOR));
        setBorder(new javax.swing.border.LineBorder(Color.LIGHT_GRAY, 1));
        setOpaque(true); // Make sure the background is visible
        
        updateAppearance();
    }
    
    /**
     * Updates the button appearance based on the parking spot status.
     */
    public void updateAppearance() {
        if (parkingSpot.isOccupied()) {
            if (parkingSpot instanceof models.HandicapParkingSpot) {
                setBackground(handicapOccupiedColor); // Orange for occupied handicap spots
            } else {
                setBackground(occupiedColor); // Darker red for occupied spots
            }
        } else if (parkingSpot instanceof models.HandicapParkingSpot) {
            setBackground(handicapColor); // Yellow for available handicap spots
        } else {
            setBackground(availableColor); // Green for available spots
        }
        
        // Make text more visible
        setForeground(Color.WHITE);
        setFont(new Font("Inter", Font.BOLD, 12));
    }
    
    /**
     * Sets the button as selected.
     */
    public void setSelected() {
        setBackground(selectedColor);
        setBorder(new javax.swing.border.LineBorder(Color.BLUE, 2));
        setForeground(Color.WHITE);
    }
    
    /**
     * Sets the button as unselected.
     */
    public void setUnselected() {
        updateAppearance();
        setBorder(new javax.swing.border.LineBorder(Color.LIGHT_GRAY, 1));
    }
    
    /**
     * Gets the associated parking spot.
     * @return The parking spot
     */
    public ParkingSpot getParkingSpot() {
        return parkingSpot;
    }
    
    /**
     * Gets the floor number of this parking spot.
     * @return The floor number
     */
    public int getFloorNumber() {
        return parkingSpot.getFloorNumber();
    }
    
    /**
     * Gets the spot ID.
     * @return The spot identifier
     */
    public String getSpotId() {
        return parkingSpot.getSpotId();
    }
    
    /**
     * Checks if this spot is occupied.
     * @return true if occupied, false otherwise
     */
    public boolean isOccupied() {
        return parkingSpot.isOccupied();
    }
    
    /**
     * Gets the license plate of the parked vehicle.
     * @return The license plate, or null if empty
     */
    public String getLicensePlate() {
        return parkingSpot.getLicensePlate();
    }
    
    /**
     * Gets the status of the parking spot.
     * @return The parking spot status
     */
    public ParkingSpotStatus getStatus() {
        return parkingSpot.getStatus();
    }
    
    /**
     * Checks if this is a handicap parking spot.
     * @return true if handicap spot, false otherwise
     */
    public boolean isHandicapSpot() {
        return parkingSpot instanceof models.HandicapParkingSpot;
    }
    
    @Override
    public String toString() {
        return String.format("ParkingSpotButton{spotId='%s', floor=%d, status=%s, occupied=%s}", 
                getSpotId(), getFloorNumber(), getStatus(), isOccupied());
    }
} 