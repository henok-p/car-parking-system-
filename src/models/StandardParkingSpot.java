package models;

import interfaces.ParkingSpot;
import enums.ParkingSpotStatus;

public class StandardParkingSpot implements ParkingSpot {
    private final String spotId;
    private final int floorNumber;
    private String licensePlate;
    private ParkingSpotStatus status;
    
    public StandardParkingSpot(String spotId, int floorNumber) {
        this.spotId = spotId;
        this.floorNumber = floorNumber;
        this.status = ParkingSpotStatus.AVAILABLE;
        this.licensePlate = null;
    }
    
    @Override
    public String getSpotId() {
        return spotId;
    }
    
    @Override
    public int getFloorNumber() {
        return floorNumber;
    }
    
    @Override
    public boolean isOccupied() {
        return status == ParkingSpotStatus.OCCUPIED;
    }
    
    @Override
    public String getLicensePlate() {
        return licensePlate;
    }
    
    @Override
    public boolean parkVehicle(String licensePlate) {
        if (status != ParkingSpotStatus.AVAILABLE) {
            return false;
        }
        
        this.licensePlate = licensePlate;
        this.status = ParkingSpotStatus.OCCUPIED;
        return true;
    }
    
    @Override
    public String unparkVehicle() {
        if (status != ParkingSpotStatus.OCCUPIED) {
            return null;
        }
        
        String removedLicensePlate = this.licensePlate;
        this.licensePlate = null;
        this.status = ParkingSpotStatus.AVAILABLE;
        return removedLicensePlate;
    }
    
    @Override
    public ParkingSpotStatus getStatus() {
        return status;
    }
    
    public void setStatus(ParkingSpotStatus status) {
        this.status = status;
    }
    
    @Override
    public String toString() {
        return String.format("StandardParkingSpot{spotId='%s', floor=%d, status=%s, licensePlate='%s'}", 
                spotId, floorNumber, status, licensePlate);
    }
} 