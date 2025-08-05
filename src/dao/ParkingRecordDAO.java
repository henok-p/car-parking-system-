package dao;

import models.ParkingRecord;
import java.util.List;

public interface ParkingRecordDAO {
    
    /**
     * Saves a new parking record to the database.
     * @param record The parking record to save
     * @return The saved parking record with generated ID
     */
    ParkingRecord save(ParkingRecord record);
    
    /**
     * Updates an existing parking record in the database.
     * @param record The parking record to update
     * @return The updated parking record
     */
    ParkingRecord update(ParkingRecord record);
    
    /**
     * Finds a parking record by its ID.
     * @param id The ID of the parking record
     * @return The found parking record, or null if not found
     */
    ParkingRecord findById(Long id);
    
    /**
     * Finds parking records by license plate.
     * @param licensePlate The license plate to search for
     * @return List of parking records with the given license plate
     */
    List<ParkingRecord> findByLicensePlate(String licensePlate);
    
    /**
     * Finds all active (not unparked) parking records.
     * @return List of active parking records
     */
    List<ParkingRecord> findActiveRecords();
    
    /**
     * Finds all parking records.
     * @return List of all parking records
     */
    List<ParkingRecord> findAll();
    
    /**
     * Deletes a parking record by its ID.
     * @param id The ID of the parking record to delete
     * @return true if the record was deleted, false otherwise
     */
    boolean deleteById(Long id);
}