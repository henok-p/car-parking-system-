package models;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.Duration;


public class ParkingRecord {
    private Long id;
    private String licensePlate;
    private int floorNumber;
    private String spotId;
    private LocalDateTime parkedAt;
    private LocalDateTime unparkedAt;
    private Duration totalParkingTime;
    private BigDecimal parkingFee;
    private LocalDateTime createdAt;
    
    // Constructors
    public ParkingRecord() {}
    
    public ParkingRecord(String licensePlate, int floorNumber, String spotId) {
        this.licensePlate = licensePlate;
        this.floorNumber = floorNumber;
        this.spotId = spotId;
        this.parkedAt = LocalDateTime.now();
        this.createdAt = LocalDateTime.now();
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getLicensePlate() {
        return licensePlate;
    }
    
    public void setLicensePlate(String licensePlate) {
        this.licensePlate = licensePlate;
    }
    
    public int getFloorNumber() {
        return floorNumber;
    }
    
    public void setFloorNumber(int floorNumber) {
        this.floorNumber = floorNumber;
    }
    
    public String getSpotId() {
        return spotId;
    }
    
    public void setSpotId(String spotId) {
        this.spotId = spotId;
    }
    
    public LocalDateTime getParkedAt() {
        return parkedAt;
    }
    
    public void setParkedAt(LocalDateTime parkedAt) {
        this.parkedAt = parkedAt;
    }
    
    public LocalDateTime getUnparkedAt() {
        return unparkedAt;
    }
    
    public void setUnparkedAt(LocalDateTime unparkedAt) {
        this.unparkedAt = unparkedAt;
    }
    
    public Duration getTotalParkingTime() {
        return totalParkingTime;
    }
    
    public void setTotalParkingTime(Duration totalParkingTime) {
        this.totalParkingTime = totalParkingTime;
    }
    
    public BigDecimal getParkingFee() {
        return parkingFee;
    }
    
    public void setParkingFee(BigDecimal parkingFee) {
        this.parkingFee = parkingFee;
    }
    
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
    
    
    public void calculateParkingTime() {
        if (parkedAt != null && unparkedAt != null) {
            this.totalParkingTime = Duration.between(parkedAt, unparkedAt);
        }
    }
    
 
    public void calculateParkingFee(BigDecimal hourlyRate, boolean isHandicap) {
        if (totalParkingTime != null) {
            long hours = totalParkingTime.toHours();
            long minutes = totalParkingTime.toMinutesPart();
            
            // Calculate hours (minimum 1 hour)
            double totalHours = Math.max(1.0, hours + (minutes / 60.0));
            
            BigDecimal fee = hourlyRate.multiply(BigDecimal.valueOf(totalHours));
            
            // Apply handicap discount if applicable
            if (isHandicap) {
                fee = fee.multiply(BigDecimal.valueOf(0.5)); // 50% discount
            }
            
            this.parkingFee = fee.setScale(2, BigDecimal.ROUND_HALF_UP);
        }
    }
    

    public boolean isCompleted() {
        return unparkedAt != null;
    }
    
   
    public String getFormattedDuration() {
        if (totalParkingTime == null) {
            return "N/A";
        }
        
        long hours = totalParkingTime.toHours();
        long minutes = totalParkingTime.toMinutesPart();
        
        if (hours > 0) {
            return String.format("%d hours, %d minutes", hours, minutes);
        } else {
            return String.format("%d minutes", minutes);
        }
    }
    
    @Override
    public String toString() {
        return String.format("ParkingRecord{id=%d, licensePlate='%s', floor=%d, spot='%s', parkedAt=%s, unparkedAt=%s, duration=%s, fee=%s}", 
                id, licensePlate, floorNumber, spotId, parkedAt, unparkedAt, getFormattedDuration(), parkingFee);
    }
} 