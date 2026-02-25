package com.safeway.controller;

import com.safeway.entity.Driver;
import com.safeway.repository.DriverRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/driver")
public class DriverController {

    @Autowired
    private DriverRepository driverRepository;

    @PostMapping("/register")
    public Driver register(@RequestBody Driver driver) {
        driver.setOnline(false);
        return driverRepository.save(driver);
    }

    @PostMapping("/go-online/{id}")
    public Driver goOnline(@PathVariable Long id) {
        Driver driver = driverRepository.findById(id).orElse(null);
        if (driver != null) {
            driver.setOnline(true);
            driverRepository.save(driver);
        }
        return driver;
    }

    @GetMapping("/online")
    public List<Driver> getOnlineDrivers() {
        return driverRepository.findByOnlineTrue();
    }
}
