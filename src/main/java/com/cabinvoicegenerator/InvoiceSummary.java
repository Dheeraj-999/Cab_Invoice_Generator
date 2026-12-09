package com.cabinvoicegenerator;

import java.util.Objects;

/**
 * Summary of an invoice containing aggregate ride details.
 */
public class InvoiceSummary {
    private final int numOfRides;
    private final double totalFare;
    private final double averageFare;

    public InvoiceSummary(int numOfRides, double totalFare) {
        this.numOfRides = numOfRides;
        this.totalFare = totalFare;
        this.averageFare = numOfRides == 0 ? 0 : totalFare / numOfRides;
    }

    public int getNumOfRides() {
        return numOfRides;
    }

    public double getTotalFare() {
        return totalFare;
    }

    public double getAverageFare() {
        return averageFare;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        InvoiceSummary that = (InvoiceSummary) o;
        return numOfRides == that.numOfRides
                && Double.compare(that.totalFare, totalFare) == 0
                && Double.compare(that.averageFare, averageFare) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(numOfRides, totalFare, averageFare);
    }

    @Override
    public String toString() {
        return "InvoiceSummary{"
                + "numOfRides=" + numOfRides
                + ", totalFare=" + totalFare
                + ", averageFare=" + averageFare
                + '}';
    }
}
