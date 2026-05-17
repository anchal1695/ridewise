package com.airtribe.ridewise;

import com.airtribe.ridewise.model.Ride;
import com.airtribe.ridewise.model.Rider;
import com.airtribe.ridewise.strategy.DefaultFareStrategy;
import com.airtribe.ridewise.strategy.FareStrategy;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class FareStrategyTest {

    @Test
    void shouldCalculateDefaultFare() {

        FareStrategy strategy =
                new DefaultFareStrategy();

        Rider rider =
                new Rider("1", "Anchal", 10);

        Ride ride =
                new Ride("101", rider, 5);

        double fare =
                strategy.calculateFare(ride);

        assertEquals(110, fare);
    }
}