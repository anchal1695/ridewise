package com.airtribe.ridewise.service;

import com.airtribe.ridewise.exception.RiderNotFoundException;
import com.airtribe.ridewise.model.Rider;

import java.util.HashMap;
import java.util.Map;

public class RiderService {

    private final Map<String, Rider> riders;

    public RiderService() {
        this.riders = new HashMap<>();
    }

    public void registerRider(Rider rider) {
        riders.put(rider.getId(), rider);
    }

    public Rider getRiderById(String riderId) {

        Rider rider = riders.get(riderId);

        if (rider == null) {
            throw new RiderNotFoundException(
                    "Rider not found with id: " + riderId
            );
        }

        return rider;
    }

    public Map<String, Rider> getAllRiders() {
        return riders;
    }
}