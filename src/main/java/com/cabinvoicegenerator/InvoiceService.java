package com.cabinvoicegenerator;

/**
 * Provides invoice generation based on user ride history.
 */
public class InvoiceService {
    private final RideRepository rideRepository;
    private final InvoiceGenerator invoiceGenerator;

    public InvoiceService(RideRepository rideRepository, InvoiceGenerator invoiceGenerator) {
        this.rideRepository = rideRepository;
        this.invoiceGenerator = invoiceGenerator;
    }

    public InvoiceSummary getInvoice(String userId) {
        Ride[] rides = rideRepository.getRides(userId);
        return invoiceGenerator.calculateFare(rides);
    }
}
