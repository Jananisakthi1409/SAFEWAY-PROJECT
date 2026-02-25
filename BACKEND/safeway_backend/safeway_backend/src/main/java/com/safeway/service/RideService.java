package com.safeway.service;

import com.safeway.entity.Driver;
import com.safeway.entity.Ride;
import com.safeway.repository.DriverRepository;
import com.safeway.repository.RideRepository;
import com.safeway.util.DistanceUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RideService {

    @Autowired
    private RideRepository rideRepository;

    @Autowired
    private DriverRepository driverRepository;

    public Ride createRide(Ride ride) {
        ride.setStatus("SEARCHING");
        ride = rideRepository.save(ride);

        assignNearestDriver(ride);
        return ride;
    }

    private void assignNearestDriver(Ride ride) {
        List<Driver> drivers = driverRepository.findByOnlineTrue();
        if (drivers.isEmpty()) return;

        Driver nearest = null;
        double minDistance = Double.MAX_VALUE;

        for (Driver driver : drivers) {
            double distance = DistanceUtil.calculateDistance(
                    ride.getPickupLat(),
                    ride.getPickupLng(),
                    driver.getLatitude(),
                    driver.getLongitude()
            );

            if (distance < minDistance) {
                minDistance = distance;
                nearest = driver;
            }
        }

        if (nearest != null) {
            ride.setDriverId(nearest.getId());
            ride.setStatus("ON_RIDE");
            rideRepository.save(ride);
        }
    }
}
