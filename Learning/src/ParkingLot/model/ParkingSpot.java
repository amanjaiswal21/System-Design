package ParkingLot.model;

public class ParkingSpot {
    private final String spotId;
    private boolean isFree;


    public ParkingSpot(String spotId) {
        this.spotId = spotId;
        isFree=true;
    }

    public boolean isFree(){
        return isFree;
    }
    public void occupySpot(){
       isFree=false;
    }
    public void releaseSpot(){
       isFree=true;
    }
    public String getSpotId(){
        return spotId;
    }
}
