package com.airtribe.ridewise.strategy;

import com.airtribe.ridewise.model.Driver;
import com.airtribe.ridewise.model.Rider;

import java.util.List;

public class LeastActiveDriverStrategy
        implements RideMatchingStrategy {

    @Override
    public Driver findDriver(
            Rider rider,
            List<Driver> drivers
    ) {

        Driver selectedDriver = null;
        int minimumTrips = Integer.MAX_VALUE;

        for (Driver driver : drivers) {

            if (!driver.isAvailable()) {
                continue;
            }

            if (driver.getTotalTrips() < minimumTrips) {
                minimumTrips = driver.getTotalTrips();
                selectedDriver = driver;
            }
        }

        return selectedDriver;
    }
}