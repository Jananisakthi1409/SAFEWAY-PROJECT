package com.safeway.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "rides")
public class Ride {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;
    private Long driverId;

    // SEARCHING, ON_RIDE, SAFE, CRITICAL
    private String status;

    private double pickupLat;
    private double pickupLng;

    // getters & setters
    public Long getId() {
        return id;
    }
 
    public void setId(Long id) {
        this.id = id;
    }
 
    public Long getUserId() {
        return userId;
    }
 
    public void setUserId(Long userId) {
        this.userId = userId;
    }
 
    public Long getDriverId() {
        return driverId;
    }
 
    public void setDriverId(Long driverId) {
        this.driverId = driverId;
    }
 
    public String getStatus() {
        return status;
    }
 
    public void setStatus(String status) {
        this.status = status;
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
