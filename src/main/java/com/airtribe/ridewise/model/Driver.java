package com.airtribe.ridewise.model;

public class Driver {

    private final String id;
    private final String name;
    private double currentLocation;
    private boolean available;
    private int totalTrips;
    private final VehicleType vehicleType;

    public Driver(
            String id,
            String name,
            double currentLocation,
            VehicleType vehicleType
    ) {

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException(
                    "Driver name cannot be empty"
            );
        }

        if (currentLocation < 0) {
            throw new IllegalArgumentException(
                    "Location cannot be negative"
            );
        }

        this.id = id;
        this.name = name;
        this.currentLocation = currentLocation;
        this.vehicleType = vehicleType;
        this.available = true;
        this.totalTrips = 0;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getCurrentLocation() {
        return currentLocation;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public int getTotalTrips() {
        return totalTrips;
    }

    public void incrementTrips() {
        totalTrips++;
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }

    @Override
    public String toString() {
        return "Driver{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", currentLocation=" + currentLocation +
                ", available=" + available +
                ", totalTrips=" + totalTrips +
                ", vehicleType=" + vehicleType +
                '}';
    }
}