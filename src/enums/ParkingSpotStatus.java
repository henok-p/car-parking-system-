package enums;

public enum ParkingSpotStatus {
    AVAILABLE("Available", "Green"),
    OCCUPIED("Occupied", "Red"),
    RESERVED("Reserved", "Yellow"),
    MAINTENANCE("Maintenance", "Gray");
    
    private final String displayName;
    private final String colorName;
    
    ParkingSpotStatus(String displayName, String colorName) {
        this.displayName = displayName;
        this.colorName = colorName;
    }
    
    public String getDisplayName() {
        return displayName;
    }
    
    public String getColorName() {
        return colorName;
    }
    
    @Override
    public String toString() {
        return displayName;
    }
} 