package com.airtribe.ridewise;

import com.airtribe.ridewise.exception.NoDriverAvailableException;
import com.airtribe.ridewise.model.Driver;
import com.airtribe.ridewise.model.Ride;
import com.airtribe.ridewise.model.RideStatus;
import com.airtribe.ridewise.model.Rider;
import com.airtribe.ridewise.model.VehicleType;
import com.airtribe.ridewise.service.DriverService;
import com.airtribe.ridewise.service.RideService;
import com.airtribe.ridewise.strategy.DefaultFareStrategy;
import com.airtribe.ridewise.strategy.NearestDriverStrategy;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class RideServiceTest {

    @Test
    void shouldCompleteRideSuccessfully() {

        DriverService driverService =
                new DriverService();

        Driver driver =
                new Driver(
                        "1",
                        "Raj",
                        12,
                        VehicleType.CAR
                );

        driverService.registerDriver(driver);

        RideService rideService =
                new RideService(
                        driverService,
                        new NearestDriverStrategy(),
                        new DefaultFareStrategy()
                );

        Rider rider =
                new Rider(
                        "10",
                        "Anchal",
                        10
                );

        Ride ride =
                rideService.requestRide(
                        rider,
                        5
                );

        rideService.completeRide(
                ride.getId()
        );

        assertEquals(
                RideStatus.COMPLETED,
                ride.getStatus()
        );
    }

    @Test
    void shouldThrowExceptionWhenNoDriverAvailable() {

        DriverService driverService =
                new DriverService();

        RideService rideService =
                new RideService(
                        driverService,
                        new NearestDriverStrategy(),
                        new DefaultFareStrategy()
                );

        Rider rider =
                new Rider(
                        "10",
                        "Anchal",
                        10
                );

        assertThrows(
                NoDriverAvailableException.class,
                () -> rideService.requestRide(
                        rider,
                        5
                )
        );
    }
}