package ParkingLot.parkingLot;

import ParkingLot.model.Ticket;
import ParkingLot.model.Vehicle;
import ParkingLot.payment.Payment;

public class ParkingLot {
    private final ParkingBuilding building;
    private final EntryGate entryGate;
    private final ExitGate exitGate;

    public ParkingLot(ParkingBuilding building, EntryGate entryGate, ExitGate exitGate) {
        this.building = building;
        this.entryGate = entryGate;
        this.exitGate = exitGate;
    }
    public Ticket vehicleArrive(Vehicle vehicle){
        return entryGate.enter(building,vehicle);
    }

    public void vehicleExit(Ticket ticket, Payment payment){
      exitGate.completeExit(building,ticket,payment);
    }
}
