package LookupStrategy;

import Entities.ParkingSpot;

import java.util.List;

public interface ParkingSpotLookupStrategy {
    ParkingSpot selectParkingSpot(List<ParkingSpot> parkingSpots);
}
