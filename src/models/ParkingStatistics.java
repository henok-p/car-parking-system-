package models;

public class ParkingStatistics {
    private final int availableSpots;
    private final int occupiedSpots;
    private final int totalSpots;
    
    public ParkingStatistics(int availableSpots, int occupiedSpots, int totalSpots) {
        this.availableSpots = availableSpots;
        this.occupiedSpots = occupiedSpots;
        this.totalSpots = totalSpots;
    }
    
    public int getAvailableSpots() {
        return availableSpots;
    }
    
    public int getOccupiedSpots() {
        return occupiedSpots;
    }
    
    public int getTotalSpots() {
        return totalSpots;
    }
    
    public double getOccupancyRate() {
        return totalSpots > 0 ? (double) occupiedSpots / totalSpots * 100 : 0.0;
    }
    
    public double getAvailabilityRate() {
        return totalSpots > 0 ? (double) availableSpots / totalSpots * 100 : 0.0;
    }
    
    @Override
    public String toString() {
        return String.format("ParkingStatistics{available=%d, occupied=%d, total=%d, occupancyRate=%.1f%%}", 
                availableSpots, occupiedSpots, totalSpots, getOccupancyRate());
    }
} 