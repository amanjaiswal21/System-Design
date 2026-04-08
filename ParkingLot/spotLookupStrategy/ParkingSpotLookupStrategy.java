package ParkingLot.spotLookupStrategy;

import ParkingLot.model.ParkingSpot;

import java.util.List;

public interface ParkingSpotLookupStrategy {
    ParkingSpot selectSpot(List<ParkingSpot> spots);
}
