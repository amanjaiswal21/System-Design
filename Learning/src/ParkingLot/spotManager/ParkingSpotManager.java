package ParkingLot.spotManager;

import ParkingLot.model.ParkingSpot;
import ParkingLot.spotLookupStrategy.ParkingSpotLookupStrategy;

import java.util.List;
import java.util.concurrent.locks.ReentrantLock;

public abstract class ParkingSpotManager {
    List<ParkingSpot> spots;
    ParkingSpotLookupStrategy strategy;
    ReentrantLock lock=new ReentrantLock();

    protected ParkingSpotManager(List<ParkingSpot> spots,
                                 ParkingSpotLookupStrategy strategy) {
        this.spots = spots;
        this.strategy = strategy;
    }


    public  ParkingSpot park(){
        lock.lock();
        try{
            ParkingSpot spot=strategy.selectSpot(spots);
            if(spot==null) throw new RuntimeException("No spot is vacant");
            spot.occupySpot();
            return spot;
        }
        finally {
            lock.unlock();
        }
    };

    public void unPark(ParkingSpot spot){
        lock.lock();
        try {
            spot.releaseSpot();
        }
        finally {
            lock.unlock();
        }
    }

    public boolean hasFree(){
      lock.lock();
      try {
          return spots.stream().anyMatch(ParkingSpot::isFree);
      }
      finally {
          lock.unlock();
      }
    }

}