package services;

import dao.ParkingRecordDAO;
import dao.impl.ParkingRecordDAOImpl;
import database.DatabaseConnection;
import interfaces.ParkingManager;
import interfaces.ParkingSpot;
import models.ParkingStatistics;
import models.StandardParkingSpot;
import models.HandicapParkingSpot;
import models.ParkingRecord;

import java.time.LocalDateTime;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class ParkingManagementService implements ParkingManager {
    private final Map<Integer, List<ParkingSpot>> parkingFloors;
    private final int totalFloors;
    private final int spotsPerFloor;
    private final ParkingRecordDAO parkingRecordDAO;
    private final DatabaseConnection dbConnection;
    private boolean databaseAvailable;
    
    // Parking fee configuration
    private static final BigDecimal HOURLY_RATE = new BigDecimal("10.00"); // $10 per hour
    
    public ParkingManagementService(int totalFloors, int spotsPerFloor) {
        this.totalFloors = totalFloors;
        this.spotsPerFloor = spotsPerFloor;
        this.parkingFloors = new HashMap<>();
        this.dbConnection = DatabaseConnection.getInstance();
        this.databaseAvailable = (dbConnection.getConnection() != null);
        this.parkingRecordDAO = new ParkingRecordDAOImpl();
        initializeParkingFloors();
        initializeDatabase();
    }
    

    
    /**
     * Initializes all parking floors with spots.
     * Demonstrates polymorphism by creating different types of parking spots.
     */
    private void initializeParkingFloors() {
        for (int floor = 1; floor <= totalFloors; floor++) {
            List<ParkingSpot> floorSpots = new ArrayList<>();
            
            for (int i = 0; i < spotsPerFloor; i++) {
                char spotChar = (char) ('A' + i);
                String spotId = String.valueOf(spotChar);
                
                // Create different types of parking spots based on position
                ParkingSpot spot;
                if (i == 0 || i == 1) { // First two spots are handicap spots
                    spot = new HandicapParkingSpot(spotId, floor);
                } else {
                    spot = new StandardParkingSpot(spotId, floor);
                }
                
                // Initialize some demo spots
                if (shouldBeInitiallyOccupied(floor, i)) {
                    spot.parkVehicle("DEMO" + floor + spotId);
                }
                
                floorSpots.add(spot);
            }
            
            parkingFloors.put(floor, floorSpots);
        }
        
        System.out.println("✓ Parking floors initialized with " + getTotalSpots() + " spots");
        System.out.println("✓ Available spots: " + getAvailableSpots());
        System.out.println("✓ Occupied spots: " + getOccupiedSpots());
    }
    
    /**
     * Determines if a spot should be initially occupied for demo purposes.
     * @param floor The floor number
     * @param spotIndex The spot index
     * @return true if the spot should be initially occupied
     */
    private boolean shouldBeInitiallyOccupied(int floor, int spotIndex) {
        return (floor == 1 && (spotIndex == 1 || spotIndex == 5 || spotIndex == 8 || spotIndex == 13 || spotIndex == 16)) ||
               (floor == 2 && (spotIndex == 3 || spotIndex == 7 || spotIndex == 11 || spotIndex == 15 || spotIndex == 19)) ||
               (floor == 3 && (spotIndex == 2 || spotIndex == 6 || spotIndex == 9 || spotIndex == 14 || spotIndex == 17));
    }
    
    @Override
    public boolean parkVehicle(int floorNumber, String spotId, String licensePlate) {
        if (licensePlate == null || licensePlate.trim().isEmpty()) {
            return false;
        }
        
        ParkingSpot spot = findSpot(floorNumber, spotId);
        if (spot == null) {
            return false;
        }
        
        // Check if spot is already occupied
        if (spot.isOccupied()) {
            return false;
        }
        
        // Park the vehicle in memory
        boolean parked = spot.parkVehicle(licensePlate.trim());
        if (parked) {
            System.out.println("✓ Vehicle parked successfully: " + licensePlate + " at " + spotId + " on Floor " + floorNumber);
            
            // Save to database if available
            if (databaseAvailable) {
                try {
                    ParkingRecord record = new ParkingRecord(licensePlate.trim(), floorNumber, spotId);
                    parkingRecordDAO.save(record);
                    System.out.println("✓ Parking record saved to database");
                } catch (Exception e) {
                    System.err.println("Error saving parking record to database: " + e.getMessage());
                    // Continue even if database operation fails
                }
            }
            
            return true;
        }
        
        return false;
    }
    
    @Override
    public String unparkVehicle(int floorNumber, String spotId) {
        ParkingSpot spot = findSpot(floorNumber, spotId);
        if (spot == null) {
            return null;
        }
        
        // Check if spot is occupied
        if (!spot.isOccupied()) {
            return null;
        }
        
        String licensePlate = spot.getLicensePlate();
        
        // Unpark the vehicle in memory
        String removedLicensePlate = spot.unparkVehicle();
        if (removedLicensePlate != null) {
            System.out.println("✓ Vehicle unparked successfully: " + removedLicensePlate + 
                    " from " + spotId + " on Floor " + floorNumber);
            
            // Update database if available
            if (databaseAvailable) {
                try {
                    // Find active parking record for this license plate and spot
                    List<ParkingRecord> activeRecords = parkingRecordDAO.findActiveRecords();
                    for (ParkingRecord record : activeRecords) {
                        if (record.getLicensePlate().equals(removedLicensePlate) && 
                            record.getFloorNumber() == floorNumber && 
                            record.getSpotId().equals(spotId)) {
                            
                            // Update the record with unpark information
                            LocalDateTime unparkedAt = LocalDateTime.now();
                            record.setUnparkedAt(unparkedAt);
                            record.calculateParkingTime();
                            record.calculateParkingFee(HOURLY_RATE, spot instanceof HandicapParkingSpot);
                            
                            parkingRecordDAO.update(record);
                            System.out.println("✓ Parking record updated in database");
                            System.out.println("✓ Parking duration: " + record.getFormattedDuration());
                            System.out.println("✓ Parking fee: $" + record.getParkingFee());
                            break;
                        }
                    }
                } catch (Exception e) {
                    System.err.println("Error updating parking record in database: " + e.getMessage());
                    // Continue even if database operation fails
                }
            }
        }
        
        return removedLicensePlate;
    }
    
    @Override
    public List<ParkingSpot> getParkingSpots(int floorNumber) {
        return parkingFloors.getOrDefault(floorNumber, new ArrayList<>());
    }
    
    @Override
    public int getAvailableSpots() {
        return (int) parkingFloors.values().stream()
                .flatMap(List::stream)
                .filter(spot -> !spot.isOccupied())
                .count();
    }
    
    @Override
    public int getOccupiedSpots() {
        return (int) parkingFloors.values().stream()
                .flatMap(List::stream)
                .filter(ParkingSpot::isOccupied)
                .count();
    }
    
    @Override
    public int getTotalSpots() {
        return totalFloors * spotsPerFloor;
    }
    
    @Override
    public ParkingStatistics getStatistics() {
        return new ParkingStatistics(getAvailableSpots(), getOccupiedSpots(), getTotalSpots());
    }
    
    /**
     * Finds a specific parking spot by floor and spot ID.
     * @param floorNumber The floor number
     * @param spotId The spot identifier
     * @return The parking spot, or null if not found
     */
    private ParkingSpot findSpot(int floorNumber, String spotId) {
        List<ParkingSpot> floorSpots = parkingFloors.get(floorNumber);
        if (floorSpots == null) {
            return null;
        }
        
        return floorSpots.stream()
                .filter(spot -> spot.getSpotId().equals(spotId))
                .findFirst()
                .orElse(null);
    }
    
    /**
     * Gets all parking floors.
     * @return Map of floor numbers to their parking spots
     */
    public Map<Integer, List<ParkingSpot>> getAllParkingFloors() {
        return new HashMap<>(parkingFloors);
    }
    
    /**
     * Initializes the database connection and loads any active parking records.
     */
    private void initializeDatabase() {
        if (!databaseAvailable) {
            System.out.println("⚠ Database not available. Running in memory-only mode.");
            return;
        }
        
        try {
            // Load active parking records from database
            List<ParkingRecord> activeRecords = parkingRecordDAO.findActiveRecords();
            System.out.println("✓ Found " + activeRecords.size() + " active parking records in database");
            
            // Synchronize memory state with database records if needed
            // This is useful when restarting the application
            for (ParkingRecord record : activeRecords) {
                ParkingSpot spot = findSpot(record.getFloorNumber(), record.getSpotId());
                if (spot != null && !spot.isOccupied()) {
                    // Only update if the spot is not already occupied in memory
                    spot.parkVehicle(record.getLicensePlate());
                    System.out.println("✓ Restored parking state for: " + record.getLicensePlate() + 
                            " at " + record.getSpotId() + " on Floor " + record.getFloorNumber());
                }
            }
            
        } catch (Exception e) {
            System.err.println("Error initializing database: " + e.getMessage());
            databaseAvailable = false;
        }
    }
    
    /**
     * Gets all parking records from the database.
     * @return List of all parking records, or empty list if database is not available
     */
    public List<ParkingRecord> getAllParkingRecords() {
        if (!databaseAvailable) {
            return new ArrayList<>();
        }
        
        try {
            return parkingRecordDAO.findAll();
        } catch (Exception e) {
            System.err.println("Error retrieving parking records: " + e.getMessage());
            return new ArrayList<>();
        }
    }
    
    /**
     * Gets active (not unparked) parking records from the database.
     * @return List of active parking records, or empty list if database is not available
     */
    public List<ParkingRecord> getActiveParkingRecords() {
        if (!databaseAvailable) {
            return new ArrayList<>();
        }
        
        try {
            return parkingRecordDAO.findActiveRecords();
        } catch (Exception e) {
            System.err.println("Error retrieving active parking records: " + e.getMessage());
            return new ArrayList<>();
        }
    }
    
    /**
     * Gets parking records for a specific license plate from the database.
     * @param licensePlate The license plate to search for
     * @return List of parking records for the license plate, or empty list if database is not available
     */
    public List<ParkingRecord> getParkingRecordsByLicensePlate(String licensePlate) {
        if (!databaseAvailable || licensePlate == null || licensePlate.trim().isEmpty()) {
            return new ArrayList<>();
        }
        
        try {
            return parkingRecordDAO.findByLicensePlate(licensePlate.trim());
        } catch (Exception e) {
            System.err.println("Error retrieving parking records by license plate: " + e.getMessage());
            return new ArrayList<>();
        }
    }
    
    /**
     * Checks if the database is available.
     * @return true if database is available, false otherwise
     */
    public boolean isDatabaseAvailable() {
        return databaseAvailable;
    }
    
    /**
     * Closes the database connection when the application is shutting down.
     */
    public void shutdown() {
        if (databaseAvailable && dbConnection != null) {
            dbConnection.closeConnection();
        }
    }
}