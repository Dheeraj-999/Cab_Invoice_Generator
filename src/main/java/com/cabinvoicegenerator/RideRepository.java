package com.cabinvoicegenerator;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Stores rides for users.
 */
public class RideRepository {
    private final Map<String, List<Ride>> userRides = new HashMap<>();

    public void addRides(String userId, Ride[] rides) {
        userRides.computeIfAbsent(userId, k -> new ArrayList<>()).addAll(Arrays.asList(rides));
    }

    public Ride[] getRides(String userId) {
        List<Ride> rides = userRides.get(userId);
        if (rides == null) {
            return new Ride[0];
        }
        return rides.toArray(new Ride[0]);
    }
}
