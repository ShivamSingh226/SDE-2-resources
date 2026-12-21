package LookupStrategy;

import Entities.ParkingSpot;

import java.util.List;

public class RandomLookupStrategy implements ParkingSpotLookupStrategy {
    @Override
    public ParkingSpot selectParkingSpot(List<ParkingSpot> parkingSpots){
        for(ParkingSpot spot : parkingSpots){
            if(spot.isFree){
                return spot;
            }
        }
        return null;
    }
}
