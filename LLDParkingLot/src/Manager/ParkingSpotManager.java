package Manager;

import Entities.ParkingSpot;
import LookupStrategy.ParkingSpotLookupStrategy;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;

public abstract class ParkingSpotManager {
    private final List<ParkingSpot> parkingSpots;
    private final ParkingSpotLookupStrategy parkingSpotLookupStrategy;
    private final ReentrantLock lock=new ReentrantLock();
    public ParkingSpotManager(List<ParkingSpot> parkingSpots, ParkingSpotLookupStrategy parkingSpotLookupStrategy) {
        this.parkingSpots = parkingSpots;
        this.parkingSpotLookupStrategy = parkingSpotLookupStrategy;

    }
    public ParkingSpot park(){
        lock.lock();
        try{
            ParkingSpot spot=parkingSpotLookupStrategy.selectParkingSpot(parkingSpots);
            if(spot==null){
                return null;
            }
            spot.occupySpot();
            return spot;
        }finally {
            lock.unlock();
        }

    }
    public void unpark(ParkingSpot spot){
        lock.lock();
        try{
           spot.releaseSpot();
        }finally {
            lock.unlock();
        }
    }
    public boolean hasFreeSpot(){
        lock.lock();
        try{
            for(ParkingSpot spot:parkingSpots){
                if(spot.isFree){
                    return true;
                }
            }
            return false;

        }finally {
            lock.unlock();
        }
    }


}
