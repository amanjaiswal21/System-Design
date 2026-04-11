package ParkingLot.pricing;

import ParkingLot.model.Ticket;

public interface PricingStrategy {
    double calculate(Ticket ticket);
}
