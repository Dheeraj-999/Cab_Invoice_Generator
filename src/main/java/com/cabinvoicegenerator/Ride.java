package com.cabinvoicegenerator;

/**
 * Represents a single cab ride with distance and duration.
 */
public class Ride {
    public final double distance;
    public final int time;
    public final RideType rideType;

    public Ride(double distance, int time) {
        this(distance, time, RideType.NORMAL);
    }

    public Ride(double distance, int time, RideType rideType) {
        this.distance = distance;
        this.time = time;
        this.rideType = rideType;
    }
}
