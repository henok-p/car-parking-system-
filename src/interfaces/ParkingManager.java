package interfaces;

import java.util.List;
import java.util.Map;
import models.ParkingStatistics;

public interface ParkingManager {
    /**
     * Parks a vehicle in the specified spot.
     * @param floorNumber The floor number
     * @param spotId The spot identifier
     * @param licensePlate The license plate of the vehicle
     * @return true if parking was successful, false otherwise
     */
    boolean parkVehicle(int floorNumber, String spotId, String licensePlate);
    
    /**
     * Removes a vehicle from the specified spot.
     * @param floorNumber The floor number
     * @param spotId The spot identifier
     * @return The license plate of the removed vehicle, or null if spot was empty
     */
    String unparkVehicle(int floorNumber, String spotId);
    
    /**
     * Gets all parking spots on a specific floor.
     * @param floorNumber The floor number
     * @return List of parking spots on the floor
     */
    List<ParkingSpot> getParkingSpots(int floorNumber);
    
    /**
     * Gets all parking floors.
     * @return Map of floor numbers to their parking spots
     */
    Map<Integer, List<ParkingSpot>> getAllParkingFloors();
    
    /**
     * Gets the total number of available spots.
     * @return The count of available spots
     */
    int getAvailableSpots();
    
    /**
     * Gets the total number of occupied spots.
     * @return The count of occupied spots
     */
    int getOccupiedSpots();
    
    /**
     * Gets the total number of parking spots.
     * @return The total count of spots
     */
    int getTotalSpots();
    
    /**
     * Gets parking statistics.
     * @return ParkingStatistics object containing current stats
     */
    ParkingStatistics getStatistics();
} 