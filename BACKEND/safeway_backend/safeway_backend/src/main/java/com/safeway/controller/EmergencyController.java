package com.safeway.controller;

import com.safeway.entity.Ride;
import com.safeway.repository.RideRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/emergency")
public class EmergencyController {

    @Autowired
    private RideRepository rideRepository;

    @PostMapping("/sos/{rideId}")
    public String triggerSOS(@PathVariable Long rideId) {
        Ride ride = rideRepository.findById(rideId).orElse(null);
        if (ride != null) {
            ride.setStatus("CRITICAL");
            rideRepository.save(ride);
            return "SOS_TRIGGERED";
        }
        return "RIDE_NOT_FOUND";
    }
}
