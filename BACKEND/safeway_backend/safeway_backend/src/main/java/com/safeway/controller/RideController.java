package com.safeway.controller;

import com.safeway.entity.Ride;
import com.safeway.repository.RideRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ride")
public class RideController {

    @Autowired
    private RideRepository rideRepository;

    @PostMapping("/need")
    public Ride needSafeRide(@RequestBody Ride ride) {
        ride.setStatus("SEARCHING");
        return rideRepository.save(ride);
    }

    @PostMapping("/accept/{rideId}/{driverId}")
    public Ride acceptRide(@PathVariable Long rideId,
                           @PathVariable Long driverId) {
        Ride ride = rideRepository.findById(rideId).orElse(null);
        if (ride != null) {
            ride.setDriverId(driverId);
            ride.setStatus("ON_RIDE");
            rideRepository.save(ride);
        }
        return ride;
    }

    @PostMapping("/end/{rideId}")
    public Ride endRide(@PathVariable Long rideId) {
        Ride ride = rideRepository.findById(rideId).orElse(null);
        if (ride != null) {
            ride.setStatus("SAFE");
            rideRepository.save(ride);
        }
        return ride;
    }
}
