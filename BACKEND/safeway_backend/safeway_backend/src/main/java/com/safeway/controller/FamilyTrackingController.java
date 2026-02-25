package com.safeway.controller;

import com.safeway.entity.Ride;
import com.safeway.repository.RideRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/family")
public class FamilyTrackingController {

    @Autowired
    private RideRepository rideRepository;

    @GetMapping("/track/{rideId}")
    public Ride trackRide(@PathVariable Long rideId) {
        return rideRepository.findById(rideId).orElse(null);
    }
}
