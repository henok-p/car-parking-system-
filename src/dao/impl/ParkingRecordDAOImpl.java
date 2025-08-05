package dao.impl;

import dao.ParkingRecordDAO;
import database.DatabaseConnection;
import models.ParkingRecord;

import java.math.BigDecimal;
import java.sql.*;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class ParkingRecordDAOImpl implements ParkingRecordDAO {
    private final Connection connection;
    
    /**
     * Constructor for ParkingRecordDAOImpl.
     * Initializes database connection.
     */
    public ParkingRecordDAOImpl() {
        this.connection = DatabaseConnection.getInstance().getConnection();
    }
    

    @Override
    public ParkingRecord save(ParkingRecord record) {
        String sql = "INSERT INTO parking_records (license_plate, floor_number, spot_id, parked_at, created_at) "
                + "VALUES (?, ?, ?, ?, ?)";
        
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, record.getLicensePlate());
            statement.setInt(2, record.getFloorNumber());
            statement.setString(3, record.getSpotId());
            statement.setTimestamp(4, Timestamp.valueOf(record.getParkedAt()));
            statement.setTimestamp(5, Timestamp.valueOf(record.getCreatedAt()));
            
            int affectedRows = statement.executeUpdate();
            
            if (affectedRows == 0) {
                throw new SQLException("Creating parking record failed, no rows affected.");
            }
            
            // SQLite-specific way to get the last inserted row ID
            try (Statement stmt = connection.createStatement();
                 ResultSet rs = stmt.executeQuery("SELECT last_insert_rowid()")) {
                if (rs.next()) {
                    record.setId(rs.getLong(1));
                } else {
                    throw new SQLException("Creating parking record failed, no ID obtained.");
                }
            }
            
            return record;
            
        } catch (SQLException e) {
            System.err.println("Error saving parking record: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }
    
    @Override
    public ParkingRecord update(ParkingRecord record) {
        String sql = "UPDATE parking_records SET license_plate = ?, floor_number = ?, spot_id = ?, "
                + "parked_at = ?, unparked_at = ?, total_parking_time = ?, parking_fee = ? "
                + "WHERE id = ?";
        
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, record.getLicensePlate());
            statement.setInt(2, record.getFloorNumber());
            statement.setString(3, record.getSpotId());
            statement.setTimestamp(4, Timestamp.valueOf(record.getParkedAt()));
            
            if (record.getUnparkedAt() != null) {
                statement.setTimestamp(5, Timestamp.valueOf(record.getUnparkedAt()));
            } else {
                statement.setNull(5, Types.TIMESTAMP);
            }
            
            if (record.getTotalParkingTime() != null) {
                statement.setLong(6, record.getTotalParkingTime().toSeconds());
            } else {
                statement.setNull(6, Types.BIGINT);
            }
            
            if (record.getParkingFee() != null) {
                statement.setBigDecimal(7, record.getParkingFee());
            } else {
                statement.setNull(7, Types.DECIMAL);
            }
            
            statement.setLong(8, record.getId());
            
            int affectedRows = statement.executeUpdate();
            
            if (affectedRows == 0) {
                throw new SQLException("Updating parking record failed, no rows affected.");
            }
            
            return record;
            
        } catch (SQLException e) {
            System.err.println("Error updating parking record: " + e.getMessage());
            return null;
        }
    }
    
    @Override
    public ParkingRecord findById(Long id) {
        String sql = "SELECT * FROM parking_records WHERE id = ?";
        
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setLong(1, id);
            
            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return mapResultSetToParkingRecord(resultSet);
                }
            }
            
        } catch (SQLException e) {
            System.err.println("Error finding parking record by ID: " + e.getMessage());
        }
        
        return null;
    }
    
    @Override
    public List<ParkingRecord> findByLicensePlate(String licensePlate) {
        String sql = "SELECT * FROM parking_records WHERE license_plate = ?";
        List<ParkingRecord> records = new ArrayList<>();
        
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, licensePlate);
            
            try (ResultSet resultSet = statement.executeQuery()) {
                while (resultSet.next()) {
                    records.add(mapResultSetToParkingRecord(resultSet));
                }
            }
            
        } catch (SQLException e) {
            System.err.println("Error finding parking records by license plate: " + e.getMessage());
        }
        
        return records;
    }
    
    @Override
    public List<ParkingRecord> findActiveRecords() {
        String sql = "SELECT * FROM parking_records WHERE unparked_at IS NULL";
        List<ParkingRecord> records = new ArrayList<>();
        
        try (Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {
            
            while (resultSet.next()) {
                records.add(mapResultSetToParkingRecord(resultSet));
            }
            
        } catch (SQLException e) {
            System.err.println("Error finding active parking records: " + e.getMessage());
        }
        
        return records;
    }
    
    @Override
    public List<ParkingRecord> findAll() {
        String sql = "SELECT * FROM parking_records ORDER BY created_at DESC";
        List<ParkingRecord> records = new ArrayList<>();
        
        try (Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {
            
            while (resultSet.next()) {
                records.add(mapResultSetToParkingRecord(resultSet));
            }
            
        } catch (SQLException e) {
            System.err.println("Error finding all parking records: " + e.getMessage());
        }
        
        return records;
    }
    
    @Override
    public boolean deleteById(Long id) {
        String sql = "DELETE FROM parking_records WHERE id = ?";
        
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setLong(1, id);
            
            int affectedRows = statement.executeUpdate();
            return affectedRows > 0;
            
        } catch (SQLException e) {
            System.err.println("Error deleting parking record: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Maps a ResultSet row to a ParkingRecord object.
     * @param resultSet The ResultSet containing parking record data
     * @return The mapped ParkingRecord object
     * @throws SQLException If a database access error occurs
     */
    private ParkingRecord mapResultSetToParkingRecord(ResultSet resultSet) throws SQLException {
        ParkingRecord record = new ParkingRecord();
        
        record.setId(resultSet.getLong("id"));
        record.setLicensePlate(resultSet.getString("license_plate"));
        record.setFloorNumber(resultSet.getInt("floor_number"));
        record.setSpotId(resultSet.getString("spot_id"));
        
        Timestamp parkedAtTimestamp = resultSet.getTimestamp("parked_at");
        if (parkedAtTimestamp != null) {
            record.setParkedAt(parkedAtTimestamp.toLocalDateTime());
        }
        
        Timestamp unparkedAtTimestamp = resultSet.getTimestamp("unparked_at");
        if (unparkedAtTimestamp != null) {
            record.setUnparkedAt(unparkedAtTimestamp.toLocalDateTime());
        }
        
        long totalParkingTimeSeconds = resultSet.getLong("total_parking_time");
        if (!resultSet.wasNull()) {
            record.setTotalParkingTime(Duration.ofSeconds(totalParkingTimeSeconds));
        }
        
        BigDecimal parkingFee = resultSet.getBigDecimal("parking_fee");
        if (parkingFee != null) {
            record.setParkingFee(parkingFee);
        }
        
        Timestamp createdAtTimestamp = resultSet.getTimestamp("created_at");
        if (createdAtTimestamp != null) {
            record.setCreatedAt(createdAtTimestamp.toLocalDateTime());
        }
        
        return record;
    }
}