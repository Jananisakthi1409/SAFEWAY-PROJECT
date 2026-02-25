package com.safeway.service;

import com.safeway.entity.Ride;
import com.safeway.repository.RideRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EmergencyService {

    @Autowired
    private RideRepository rideRepository;

    public String triggerSOS(Long rideId) {
        Ride ride = rideRepository.findById(rideId).orElse(null);
        if (ride == null) return "RIDE_NOT_FOUND";

        ride.setStatus("CRITICAL");
        rideRepository.save(ride);

        // Firebase skipped for now
        System.out.println("🚨 SOS TRIGGERED for Ride ID: " + rideId);

        return "SOS_TRIGGERED";
    }
}
