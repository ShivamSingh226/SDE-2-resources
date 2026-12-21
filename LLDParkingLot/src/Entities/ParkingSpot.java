package Entities;

public class ParkingSpot {
    private final String id;
    public boolean isFree=true;
    public ParkingSpot(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }


    public void occupySpot(){
        isFree=false;
    }
    public void releaseSpot(){
        isFree=true;
    }
}
