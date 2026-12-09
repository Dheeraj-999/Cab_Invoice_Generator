package com.cabinvoicegenerator;

/**
 * Defines fare rules for supported ride categories.
 */
public enum RideType {
    NORMAL(10.0, 1.0, 5.0),
    PREMIUM(15.0, 2.0, 20.0);

    private final double costPerKilometer;
    private final double costPerMinute;
    private final double minimumFare;

    RideType(double costPerKilometer, double costPerMinute, double minimumFare) {
        this.costPerKilometer = costPerKilometer;
        this.costPerMinute = costPerMinute;
        this.minimumFare = minimumFare;
    }

    public double calculateFare(double distance, int time) {
        double totalFare = distance * costPerKilometer + time * costPerMinute;
        return Math.max(totalFare, minimumFare);
    }
}
