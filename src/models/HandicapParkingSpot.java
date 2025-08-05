package models;

import enums.ParkingSpotStatus;

public class HandicapParkingSpot extends StandardParkingSpot {
    private static final double HANDICAP_DISCOUNT_RATE = 0.5; // 50% discount
    
    public HandicapParkingSpot(String spotId, int floorNumber) {
        super(spotId, floorNumber);
    }
    
   
    public double getDiscountRate() {
        return HANDICAP_DISCOUNT_RATE;
    }
    
    
    public double calculateParkingFee(double baseRate) {
        return baseRate * (1 - HANDICAP_DISCOUNT_RATE);
    }
    
    @Override
    public String toString() {
        return String.format("HandicapParkingSpot{spotId='%s', floor=%d, status=%s, discount=%.1f%%}", 
                getSpotId(), getFloorNumber(), getStatus(), getDiscountRate() * 100);
    }
} 