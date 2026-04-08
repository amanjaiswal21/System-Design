package ParkingLot.parkingLot;

import ParkingLot.model.Ticket;
import ParkingLot.model.Vehicle;

public class EntryGate {
    public Ticket enter(ParkingBuilding building, Vehicle vehicle){
      return building.allocate(vehicle);
    }
}
