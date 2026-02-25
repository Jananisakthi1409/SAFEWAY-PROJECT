package com.safeway.dto;

public class LocationDTO {

    private Long rideId;
    private Long driverId;

    private double latitude;
    private double longitude;

    public Long getRideId() {
        return rideId;
    }
 
    public void setRideId(Long rideId) {
        this.rideId = rideId;
    }
 
    public Long getDriverId() {
        return driverId;
    }
 
    public void setDriverId(Long driverId) {
        this.driverId = driverId;
    }
 
    public double getLatitude() {
        return latitude;
    }
 
    public void setLatitude(double latitude) {
        this.latitude = latitude;
    }
 
    public double getLongitude() {
        return longitude;
    }
 
    public void setLongitude(double longitude) {
        this.longitude = longitude;
    }
}
