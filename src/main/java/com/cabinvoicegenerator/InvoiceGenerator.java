package com.cabinvoicegenerator;

/**
 * Generates fare and invoice summaries for cab rides.
 */
public class InvoiceGenerator {

    public double calculateFare(double distance, int time) {
        return calculateFare(new Ride(distance, time, RideType.NORMAL));
    }

    public double calculateFare(Ride ride) {
        return ride.rideType.calculateFare(ride.distance, ride.time);
    }

    public InvoiceSummary calculateFare(Ride[] rides) {
        double totalFare = 0;
        for (Ride ride : rides) {
            totalFare += calculateFare(ride);
        }
        return new InvoiceSummary(rides.length, totalFare);
    }
}
