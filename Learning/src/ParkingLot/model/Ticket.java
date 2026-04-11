package ParkingLot.model;

import ParkingLot.parkingLot.ParkingLevel;

import java.time.LocalDateTime;

public class Ticket {
    public Vehicle vehicle;
    public ParkingSpot spot;
    public ParkingLevel level;
    public LocalDateTime entryTime;


    public Ticket(Vehicle vehicle, ParkingSpot spot, ParkingLevel level) {
        this.vehicle = vehicle;
        this.spot = spot;
        this.level = level;
        this.entryTime = LocalDateTime.now();
    }

}
