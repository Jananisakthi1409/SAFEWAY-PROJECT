package com.safeway.dto;

public class RideRequest {

    private Long userId;
    private double pickupLat;
    private double pickupLng;

    public Long getUserId() {
        return userId;
    }
 
    public void setUserId(Long userId) {
        this.userId = userId;
    }
 
    public double getPickupLat() {
        return pickupLat;
    }
 
    public void setPickupLat(double pickupLat) {
        this.pickupLat = pickupLat;
    }
 
    public double getPickupLng() {
        return pickupLng;
    }
 
    public void setPickupLng(double pickupLng) {
        this.pickupLng = pickupLng;
    }
}
