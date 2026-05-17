package com.airtribe.ridewise.service;

import com.airtribe.ridewise.exception.NoDriverAvailableException;
import com.airtribe.ridewise.exception.RideNotFoundException;
import com.airtribe.ridewise.model.Driver;
import com.airtribe.ridewise.model.FareReceipt;
import com.airtribe.ridewise.model.Ride;
import com.airtribe.ridewise.model.Rider;
import com.airtribe.ridewise.strategy.FareStrategy;
import com.airtribe.ridewise.strategy.RideMatchingStrategy;
import com.airtribe.ridewise.util.IdGenerator;

import java.util.ArrayList;
import java.util.List;

public class RideService {

    private final DriverService driverService;
    private final RideMatchingStrategy
            rideMatchingStrategy;
    private final FareStrategy fareStrategy;

    private final List<Ride> rides;

    public RideService(
            DriverService driverService,
            RideMatchingStrategy rideMatchingStrategy,
            FareStrategy fareStrategy
    ) {

        this.driverService = driverService;
        this.rideMatchingStrategy =
                rideMatchingStrategy;
        this.fareStrategy = fareStrategy;

        this.rides = new ArrayList<>();
    }

    public Ride requestRide(
            Rider rider,
            double distance
    ) {

        Ride ride =
                new Ride(
                        IdGenerator.generateId(),
                        rider,
                        distance
                );

        Driver assignedDriver =
                rideMatchingStrategy.findDriver(
                        rider,
                        driverService.getAvailableDrivers()
                );

        if (assignedDriver == null) {
            throw new NoDriverAvailableException(
                    "No drivers available currently."
            );
        }

        assignedDriver.setAvailable(false);

        ride.assignDriver(assignedDriver);

        double fare =
                fareStrategy.calculateFare(ride);

        FareReceipt fareReceipt =
                new FareReceipt(
                        ride.getId(),
                        fare
                );

        ride.attachReceipt(fareReceipt);

        rides.add(ride);

        return ride;
    }

    public void completeRide(String rideId) {

        Ride ride = findRideById(rideId);

        ride.completeRide();

        Driver driver = ride.getDriver();

        driver.setAvailable(true);
        driver.incrementTrips();
    }

    public Ride findRideById(String rideId) {

        for (Ride ride : rides) {

            if (ride.getId().equals(rideId)) {
                return ride;
            }
        }

        throw new RideNotFoundException(
                "Ride not found with id: " + rideId
        );
    }

    public List<Ride> getAllRides() {
        return rides;
    }
}