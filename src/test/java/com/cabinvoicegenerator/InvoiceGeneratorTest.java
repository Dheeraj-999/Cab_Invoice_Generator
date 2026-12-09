package com.cabinvoicegenerator;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class InvoiceGeneratorTest {
    private InvoiceGenerator invoiceGenerator;

    @BeforeEach
    void setUp() {
        invoiceGenerator = new InvoiceGenerator();
    }

    @Test
    void givenDistanceAndTime_ShouldReturnTotalFare() {
        double distance = 2.0;
        int time = 5;
        double fare = invoiceGenerator.calculateFare(distance, time);
        assertEquals(25.0, fare, 0.0);
    }

    @Test
    void givenLessDistanceOrTime_ShouldReturnMinimumFare() {
        double distance = 0.1;
        int time = 1;
        double fare = invoiceGenerator.calculateFare(distance, time);
        assertEquals(5.0, fare, 0.0);
    }

    @Test
    void givenMultipleRides_ShouldReturnInvoiceSummary() {
        Ride[] rides = {
                new Ride(2.0, 5),
                new Ride(0.1, 1)
        };
        InvoiceSummary summary = invoiceGenerator.calculateFare(rides);
        InvoiceSummary expectedSummary = new InvoiceSummary(2, 30.0);
        assertEquals(expectedSummary, summary);
    }

    @Test
    void givenPremiumRide_ShouldReturnPremiumFare() {
        Ride ride = new Ride(2.0, 5, RideType.PREMIUM);
        double fare = invoiceGenerator.calculateFare(ride);
        assertEquals(40.0, fare, 0.0);
    }

    @Test
    void givenPremiumRideWithLowValues_ShouldReturnPremiumMinimumFare() {
        Ride ride = new Ride(0.2, 1, RideType.PREMIUM);
        double fare = invoiceGenerator.calculateFare(ride);
        assertEquals(20.0, fare, 0.0);
    }
}
