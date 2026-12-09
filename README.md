# Cab Invoice Generator

A subscription-based cab invoice generator. Customers book cabs and pay the aggregated bill at the end of the month.

## Problem Statement

The cab service supports:
- **Normal rides**: Rs. 10 per km, Rs. 1 per minute, minimum fare Rs. 5
- **Premium rides**: Rs. 15 per km, Rs. 2 per minute, minimum fare Rs. 20

The invoice generator:
- Calculates fare for a single ride (distance + time), honoring the minimum fare.
- Calculates aggregate fare for multiple rides.
- Returns an enhanced invoice summary containing:
  - Total number of rides
  - Total fare
  - Average fare per ride
- Looks up rides by user ID via a `RideRepository` and returns the user's invoice through `InvoiceService`.

## Project Structure

```
src/
  main/
    java/
      com/cabinvoicegenerator/
        Ride.java
        RideType.java
        InvoiceSummary.java
        InvoiceGenerator.java
        RideRepository.java
        InvoiceService.java
  test/
    java/
      com/cabinvoicegenerator/
        InvoiceGeneratorTest.java
        InvoiceServiceTest.java
pom.xml
```

## Fare Rules

| Ride Type | Cost per km | Cost per minute | Minimum fare |
|-----------|-------------|-----------------|--------------|
| Normal    | Rs. 10      | Rs. 1           | Rs. 5        |
| Premium   | Rs. 15      | Rs. 2           | Rs. 20       |

`Fare = max((distance * costPerKm) + (time * costPerMinute), minimumFare)`

## Tech Stack

- Java 8+
- Maven
- JUnit 5

## Build & Test

```bash
mvn test
```

## Usage Example

```java
RideRepository rideRepository = new RideRepository();
InvoiceGenerator invoiceGenerator = new InvoiceGenerator();
InvoiceService invoiceService = new InvoiceService(rideRepository, invoiceGenerator);

rideRepository.addRides("user-1", new Ride[] {
        new Ride(2.0, 5, RideType.NORMAL),
        new Ride(1.0, 2, RideType.PREMIUM)
});

InvoiceSummary summary = invoiceService.getInvoice("user-1");
// summary.getNumOfRides()  -> 2
// summary.getTotalFare()   -> 45.0
// summary.getAverageFare() -> 22.5
```
