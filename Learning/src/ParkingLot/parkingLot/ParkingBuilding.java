package ParkingLot.parkingLot;

import ParkingLot.model.ParkingSpot;
import ParkingLot.model.Ticket;
import ParkingLot.model.Vehicle;
import ParkingLot.pricing.CostComputation;

import java.util.List;

public class ParkingBuilding {
    private final List<ParkingLevel> levels;

    public ParkingBuilding(List<ParkingLevel> levels, CostComputation costComputation) {
        this.levels = levels;
    }

    public Ticket allocate(Vehicle vehicle) {
        for (ParkingLevel level : levels) {
            if (level.hasAvailiability(vehicle.getVehicleType())) {
                ParkingSpot spot = level.park(vehicle.getVehicleType());
                if (spot != null) {
                    Ticket ticket = new Ticket(vehicle, spot, level);
                    System.out.println("Parking allocated at level: "
                            + level.getLevelNo()
                            + " spot: " + spot.getSpotId());
                    return ticket;

                }
            }
        }
        throw new RuntimeException("Parking Full");
    }

    public void release(Ticket ticket) {
      ticket.level.unPark(ticket.vehicle.getVehicleType(),ticket.spot);
    }
}
