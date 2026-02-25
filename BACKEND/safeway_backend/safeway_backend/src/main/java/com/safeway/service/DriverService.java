package com.safeway.service;

import com.safeway.entity.Driver;
import com.safeway.repository.DriverRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DriverService {

    @Autowired
    private DriverRepository driverRepository;

    public Driver registerDriver(Driver driver) {
        driver.setOnline(false);
        return driverRepository.save(driver);
    }

    public Driver goOnline(Long driverId) {
        Driver driver = driverRepository.findById(driverId).orElse(null);
        if (driver != null) {
            driver.setOnline(true);
            driverRepository.save(driver);
        }
        return driver;
    }

    public List<Driver> getOnlineDrivers() {
        return driverRepository.findByOnlineTrue();
    }
}
