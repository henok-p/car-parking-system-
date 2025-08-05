package interfaces;

import enums.ParkingSpotStatus;


public interface ParkingSpot {
   
    String getSpotId();
    
   
    int getFloorNumber();
    
    
    boolean isOccupied();
    
    
    String getLicensePlate();
    
    
    boolean parkVehicle(String licensePlate);
    
    String unparkVehicle();
    
    ParkingSpotStatus getStatus();
} 