package com.cabinvoicegenerator;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class InvoiceServiceTest {

    @Test
    void givenUserId_ShouldReturnInvoiceSummary() {
        RideRepository rideRepository = new RideRepository();
        InvoiceGenerator invoiceGenerator = new InvoiceGenerator();
        InvoiceService invoiceService = new InvoiceService(rideRepository, invoiceGenerator);

        String userId = "user-1";
        Ride[] rides = {
                new Ride(2.0, 5, RideType.NORMAL),
                new Ride(1.0, 2, RideType.PREMIUM)
        };
        rideRepository.addRides(userId, rides);

        InvoiceSummary summary = invoiceService.getInvoice(userId);
        InvoiceSummary expectedSummary = new InvoiceSummary(2, 45.0);

        assertEquals(expectedSummary, summary);
        assertEquals(2, summary.getNumOfRides());
        assertEquals(45.0, summary.getTotalFare(), 0.0);
        assertEquals(22.5, summary.getAverageFare(), 0.0);
    }

    @Test
    void givenUnknownUser_ShouldReturnEmptyInvoiceSummary() {
        RideRepository rideRepository = new RideRepository();
        InvoiceService invoiceService = new InvoiceService(rideRepository, new InvoiceGenerator());

        InvoiceSummary summary = invoiceService.getInvoice("unknown-user");
        InvoiceSummary expectedSummary = new InvoiceSummary(0, 0.0);

        assertEquals(expectedSummary, summary);
    }
}
