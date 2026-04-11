package ParkingLot.spotLookupStrategy;

import ParkingLot.model.ParkingSpot;

import java.util.List;

public class RandomSpotLookupStrategy implements ParkingSpotLookupStrategy {
    @Override
    public ParkingSpot selectSpot(List<ParkingSpot> spots) {
       for(ParkingSpot spot:spots){
           if(spot.isFree()){
               return spot;
           }
       }
       return null;
    }
}
