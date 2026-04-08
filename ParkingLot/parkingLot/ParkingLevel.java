package ParkingLot.parkingLot;

import ParkingLot.Enum.VehicleType;
import ParkingLot.model.ParkingSpot;
import ParkingLot.spotManager.ParkingSpotManager;

import java.util.Map;

public class ParkingLevel {
    private final int levelNo;
    private final Map<VehicleType, ParkingSpotManager> managers;

    public ParkingLevel(int levelNumber,
                        Map<VehicleType, ParkingSpotManager> managers) {
        this.levelNo = levelNumber;
        this.managers = managers;
    }


    public ParkingSpot park(VehicleType vehicleType) {
        ParkingSpotManager manager = managers.get(vehicleType);
        return manager.park();
    }

    public void unPark(VehicleType vehicleType, ParkingSpot spot) {
        ParkingSpotManager manager = managers.get(vehicleType);
        manager.unPark(spot);
    }

    public boolean hasAvailiability(VehicleType vehicleType) {
        ParkingSpotManager manager = managers.get(vehicleType);
        return manager.hasFree();
    }

    public int getLevelNo(){
        return levelNo;
    }
}

