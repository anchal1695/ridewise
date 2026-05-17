package com.airtribe.ridewise.strategy;

import com.airtribe.ridewise.model.Ride;

public class PeakHourFareStrategy
        implements FareStrategy {

    private static final double BASE_FARE = 50;
    private static final double PER_KM_RATE = 12;
    private static final double SURGE = 1.5;

    @Override
    public double calculateFare(Ride ride) {

        double normalFare =
                BASE_FARE +
                        (ride.getDistance() * PER_KM_RATE);

        return normalFare * SURGE;
    }
}