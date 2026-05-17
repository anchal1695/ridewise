package com.airtribe.ridewise;

import com.airtribe.ridewise.model.Driver;
import com.airtribe.ridewise.model.Rider;
import com.airtribe.ridewise.model.VehicleType;
import com.airtribe.ridewise.strategy.NearestDriverStrategy;
import com.airtribe.ridewise.strategy.RideMatchingStrategy;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class RideMatchingStrategyTest {

    @Test
    void shouldFindNearestDriver() {

        Driver d1 =
                new Driver(
                        "1",
                        "Raj",
                        5,
                        VehicleType.CAR
                );

        Driver d2 =
                new Driver(
                        "2",
                        "Aman",
                        15,
                        VehicleType.CAR
                );

        Rider rider =
                new Rider(
                        "10",
                        "Anchal",
                        10
                );

        List<Driver> drivers =
                List.of(d1, d2);

        RideMatchingStrategy strategy =
                new NearestDriverStrategy();

        Driver assigned =
                strategy.findDriver(
                        rider,
                        drivers
                );

        assertEquals(
                "Raj",
                assigned.getName()
        );
    }
}