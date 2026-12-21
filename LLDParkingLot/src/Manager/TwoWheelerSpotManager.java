package Manager;

import Entities.ParkingSpot;
import LookupStrategy.ParkingSpotLookupStrategy;

import java.util.List;

public class TwoWheelerSpotManager extends ParkingSpotManager{
    public TwoWheelerSpotManager(List<ParkingSpot> parkingSpotList, ParkingSpotLookupStrategy parkingSpotLookupStrategy){
        super(parkingSpotList, parkingSpotLookupStrategy);

    }
}
